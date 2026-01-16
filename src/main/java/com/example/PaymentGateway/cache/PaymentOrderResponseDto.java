package com.example.PaymentGateway.cache;

public class PaymentOrderResponseDto {
    private String orderId;
    private String merchantId;
    private Long ttl;

    public PaymentOrderResponseDto(String orderId, String merchantId, Long ttl) {
        this.orderId = orderId;
        this.merchantId = merchantId;
        this.ttl = ttl;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public Long getTtl() {
        return ttl;
    }

    public void setTtl(Long ttl) {
        this.ttl = ttl;
    }
}
