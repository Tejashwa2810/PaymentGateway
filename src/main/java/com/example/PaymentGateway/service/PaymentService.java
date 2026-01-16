package com.example.PaymentGateway.service;

import com.example.PaymentGateway.cache.PaymentOrder;
import com.example.PaymentGateway.cache.PaymentOrderCache;
import com.example.PaymentGateway.dto.PaymentRequest;
import com.example.PaymentGateway.model.Payment;
import com.example.PaymentGateway.repository.PaymentRepository;
import com.example.PaymentGateway.strategy.PaymentMethodStrategy;
import com.stripe.exception.StripeException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Transactional
@Service
public class PaymentService {

    private final PaymentMethodStrategy paymentMethodStrategy;
    private final PaymentOrderCache paymentOrderCache;
    private final PaymentRepository paymentRepository;

    public PaymentService(
            PaymentMethodStrategy paymentMethodStrategy,
            PaymentOrderCache paymentOrderCache,
            PaymentRepository paymentRepository) {

        this.paymentMethodStrategy = paymentMethodStrategy;
        this.paymentOrderCache = paymentOrderCache;
        this.paymentRepository = paymentRepository;
    }

    public CompletableFuture<String> makePayment(PaymentRequest paymentRequest) throws StripeException {

        // Idempotency check using cache
        if (paymentOrderCache.getPaymentOrderFromCache(
                paymentRequest.getOrderId(),
                paymentRequest.getMerchantId()) != null) {

            return CompletableFuture.completedFuture("Payment done by UPI");
        }

        // Create payment
        Payment payment = new Payment(
                paymentRequest.getMerchantId(),
                paymentRequest.getOrderId(),
                paymentRequest.getAmount(),
                paymentRequest.getCurrency(),
                paymentRequest.getPaymentMethod()
        );

        payment.setProcessingState();
        payment.setSuccessState();

        // Save payment
        paymentRepository.save(payment);

        // Put order in cache (idempotency lock)
        paymentOrderCache.put(
                new PaymentOrder(
                        paymentRequest.getOrderId(),
                        paymentRequest.getMerchantId()
                )
        );

        // Call payment gateway
        return paymentMethodStrategy.payNow(
                paymentRequest.getOrderId(),
                paymentRequest.getAmount(),
                paymentRequest.getPaymentMethod()
        );
    }
}
