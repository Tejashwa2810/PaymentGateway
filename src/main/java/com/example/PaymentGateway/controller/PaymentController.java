package com.example.PaymentGateway.controller;

import com.example.PaymentGateway.dto.PaymentRequest;
import com.example.PaymentGateway.service.PaymentService;
import com.stripe.exception.StripeException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
public class PaymentController {

    private PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/pay")
    public CompletableFuture<ResponseEntity<String>> pay(
            @RequestBody PaymentRequest request) throws StripeException {

        return paymentService.makePayment(request)
                .thenApply(ResponseEntity::ok);
    }
}

