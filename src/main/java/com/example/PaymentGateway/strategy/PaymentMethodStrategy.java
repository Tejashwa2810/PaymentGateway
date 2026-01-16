package com.example.PaymentGateway.strategy;

import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class PaymentMethodStrategy {

    private final CardPayment cardPayment;
    private final UpiPayment upiPayment;

    public PaymentMethodStrategy(CardPayment cardPayment,
                                 UpiPayment upiPayment) {
        this.cardPayment = cardPayment;
        this.upiPayment = upiPayment;
    }

    public CompletableFuture<String> payNow(String orderId, Long amount, String paymentMethod) {

        if ("CARD".equals(paymentMethod)) {
            return cardPayment.makePayment(orderId, amount);
        } else if ("UPI".equals(paymentMethod)) {
            return upiPayment.makePayment(orderId, amount);
        }

        throw new IllegalArgumentException("Unsupported payment method");
    }
}
