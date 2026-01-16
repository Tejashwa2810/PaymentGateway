package com.example.PaymentGateway.strategy;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentLink;
import com.stripe.model.Price;
import com.stripe.param.PaymentLinkCreateParams;
import com.stripe.param.PriceCreateParams;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

//@Component
//public class CardPayment implements PaymentStrategy{

//    @Value("${stripe.secret-key}")
//    private String stripeSecretKey;
//
//    @Override
//    public String makePayment(String orderId, Long amount) throws StripeException {
//        Stripe.apiKey = stripeSecretKey;
//
//        PriceCreateParams params =
//                PriceCreateParams.builder()
//                        .setCurrency("inr")
//                        .setUnitAmount(amount*100)
//                        .setProductData(
//                                PriceCreateParams.ProductData.builder().setName("Gold Plan").build()
//                        )
//                        .build();
//
//        Price price = Price.create(params);
//
//
//        // Creating Payment Link
//        PaymentLinkCreateParams paymentParams =
//                PaymentLinkCreateParams.builder()
//                        .addLineItem(
//                                PaymentLinkCreateParams.LineItem.builder()
//                                        .setPrice(price.getId())
//                                        .setQuantity(1L)
//                                        .build()
//                        )
//                        .build();
//
//        PaymentLink paymentLink = PaymentLink.create(paymentParams);
//
//        return paymentLink.getUrl();
//    }
//}


@Component
public class CardPayment implements PaymentStrategy {

    @Value("${stripe.secret-key}")
    private String stripeSecretKey;

    private final Executor paymentServiceExecutor;

    public CardPayment(
            @Qualifier("paymentServiceExecutor") Executor paymentServiceExecutor) {
        this.paymentServiceExecutor = paymentServiceExecutor;
    }

    @Override
    public CompletableFuture<String> makePayment(String orderId, Long amount) {

        return CompletableFuture
                .supplyAsync(() -> {
                    Stripe.apiKey = stripeSecretKey;

                    PriceCreateParams params =
                            PriceCreateParams.builder()
                                    .setCurrency("inr")
                                    .setUnitAmount(amount * 100)
                                    .setProductData(
                                            PriceCreateParams.ProductData.builder()
                                                    .setName("Gold Plan")
                                                    .build()
                                    )
                                    .build();

                    try {
                        return Price.create(params);
                    } catch (StripeException e) {
                        throw new RuntimeException(e);
                    }
                }, paymentServiceExecutor)
                .thenCompose(price ->
                        CompletableFuture.supplyAsync(() -> {

                            PaymentLinkCreateParams paymentLinkParams =
                                    PaymentLinkCreateParams.builder()
                                            .addLineItem(
                                                    PaymentLinkCreateParams.LineItem.builder()
                                                            .setPrice(price.getId())
                                                            .setQuantity(1L)
                                                            .build()
                                            )
                                            .build();

                            PaymentLink paymentLink =
                                    null;
                            try {
                                paymentLink = PaymentLink.create(paymentLinkParams);
                            } catch (StripeException e) {
                                throw new RuntimeException(e);
                            }

                            return paymentLink.getUrl();
                        }, paymentServiceExecutor)
                );
    }
}