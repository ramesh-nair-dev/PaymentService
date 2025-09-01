package com.example.paymentservice.paymentGateway;


public interface PaymentGateway {
    String generatePaymentLink(String email, String phoneNumber, Long amount, String orderId);
}
