package com.example.PaymentGateway.cache;

import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

@Component
public class PaymentOrderCache {
    private static final long TTL_MILLIS = 3_600_000;

    private final ConcurrentHashMap<PaymentOrder, Long> cache = new ConcurrentHashMap<>();

    public void put(PaymentOrder paymentOrder) {

        PaymentOrder key =
                new PaymentOrder(paymentOrder.getOrderId(), paymentOrder.getMerchantId());

        long now = System.currentTimeMillis();

        cache.compute(key, (k, existingExpiry) -> {

            if (existingExpiry != null && existingExpiry > now) {
                return existingExpiry; // still valid
            }

            return now + TTL_MILLIS;
        });
    }

    public PaymentOrderResponseDto getPaymentOrderFromCache(String orderId, String merchantId) {

        PaymentOrder key = new PaymentOrder(orderId, merchantId);
        Long expiryTime = cache.get(key);

        if (expiryTime == null) {
            return null; // NOT in cache
        }

        if (expiryTime < System.currentTimeMillis()) {
            cache.remove(key); // expired
            return null;
        }

        return new PaymentOrderResponseDto(orderId, merchantId, expiryTime);
    }

}
