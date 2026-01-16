package com.example.PaymentGateway.cache;

import java.util.Objects;

public class PaymentOrder {

    private String orderId;
    private String merchantId;

    public PaymentOrder(String orderId, String merchantId) {
        this.orderId = orderId;
        this.merchantId = merchantId;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getMerchantId() {
        return merchantId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PaymentOrder that = (PaymentOrder) o;
        return Objects.equals(orderId, that.orderId)
                && Objects.equals(merchantId, that.merchantId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, merchantId);
    }
}
