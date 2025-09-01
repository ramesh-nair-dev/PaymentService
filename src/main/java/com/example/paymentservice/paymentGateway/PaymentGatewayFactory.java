package com.example.paymentservice.paymentGateway;

import java.util.Random;

public class PaymentGatewayFactory {
    public static PaymentGateway getPaymentGateway(String gatewayName) {
        if (gatewayName.equalsIgnoreCase("Razorpay")) {
            return new RazorpayGateway();
        } else if (gatewayName.equalsIgnoreCase("Stripe")) {
            return new StripeGateway();
        } else {
            throw new IllegalArgumentException("Invalid payment gateway: " + gatewayName);
        }
    }
}
