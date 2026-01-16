package com.example.PaymentGateway.strategy;

import java.util.concurrent.CompletableFuture;

public interface PaymentStrategy {
    CompletableFuture<String> makePayment(String orderId, Long amount);
}
