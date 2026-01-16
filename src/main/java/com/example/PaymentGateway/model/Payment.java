package com.example.PaymentGateway.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String merchantId;
    private String orderId;
    private Long amount;
    private String currency;
    private String paymentMethod;
    private PaymentState paymentState;

    public Payment(String merchantId, String orderId, Long amount, String currency, String paymentMethod) {
        this.merchantId = merchantId;
        this.orderId = orderId;
        this.amount = amount;
        this.currency = currency;
        this.paymentMethod = paymentMethod;
        this.setCreatedState();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public PaymentState getPaymentState() {
        return paymentState;
    }

    public synchronized void setCreatedState(){
        this.paymentState = PaymentState.CREATED;
    }

    public synchronized void setProcessingState(){
        this.paymentState = PaymentState.PROCESSING;
    }

    public synchronized void setSuccessState(){
        this.paymentState = PaymentState.SUCCESS;
    }

    public synchronized void setFailedState(){
        this.paymentState = PaymentState.FAILED;
    }

    public synchronized void setCancelledState(){
        this.paymentState = PaymentState.CANCELLED;
    }
}
