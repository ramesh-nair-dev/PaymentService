package com.example.paymentservice.paymentGateway;


public class StripeGateway implements PaymentGateway{
    @Override
    public String generatePaymentLink(String email, String phoneNumber, Long amount, String orderId) {
        return "";
    }
}
