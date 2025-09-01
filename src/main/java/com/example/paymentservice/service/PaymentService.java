package com.example.paymentservice.service;

import com.example.paymentservice.paymentGateway.PaymentGatewayFactory;
import com.example.paymentservice.repository.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public String generatePaymentLink(
            String email,
            String phoneNumber,
            Long amount,
            String orderId,
            String paymentGateway)
    {
        return PaymentGatewayFactory.getPaymentGateway(paymentGateway).
                              generatePaymentLink(email, phoneNumber, amount, orderId);
    }
}
