package com.example.PaymentGateway.strategy;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import org.json.JSONObject;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class UpiPayment implements PaymentStrategy {

//    @Override
//    public String makePayment(String orderId, Long amount) {
//
//        try {
//            RazorpayClient razorpay =
//                    new RazorpayClient("rzp_test_xxxxx", "rzp_secret_xxxxx");
//
//            JSONObject paymentLinkRequest = new JSONObject();
//            paymentLinkRequest.put("amount", amount * 100);
//            paymentLinkRequest.put("currency", "INR");
//            paymentLinkRequest.put("description", "Order " + orderId);
//
//            JSONObject customer = new JSONObject();
//            customer.put("name", "Tej");
//            customer.put("email", "jhansley490@gmail.com");
//
//            paymentLinkRequest.put("customer", customer);
//
//            JSONObject notify = new JSONObject();
//            notify.put("sms", true);
//            notify.put("email", true);
//
//            paymentLinkRequest.put("notify", notify);
//
//            paymentLinkRequest.put("callback_url", "https://example.com/payment/callback");
//            paymentLinkRequest.put("callback_method", "get");
//
//            PaymentLink paymentLink = razorpay.paymentLink.create(paymentLinkRequest);
//
//            // THIS is the payment URL
//            return paymentLink.get("short_url");
//
//        } catch (RazorpayException e) {
//            throw new RuntimeException("UPI payment failed", e);
//        }
//    }

    @Override
    public CompletableFuture<String> makePayment(String orderId, Long amount) {
        return CompletableFuture.completedFuture("Payment done by UPI");
    }
}
