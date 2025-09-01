package com.example.paymentservice.controller;

import com.example.paymentservice.dtos.PaymentLinkGenerateRequestDTO;
import com.example.paymentservice.service.PaymentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/generate-payment-link")
    public String generatePayement(@RequestBody
                                       PaymentLinkGenerateRequestDTO paymentLinkGenerateRequestDTO
    ) {
        return paymentService.generatePaymentLink(
                paymentLinkGenerateRequestDTO.getEmail(),
                paymentLinkGenerateRequestDTO.getPhoneNumber(),
                paymentLinkGenerateRequestDTO.getAmount(),
                paymentLinkGenerateRequestDTO.getOrderId(),
                paymentLinkGenerateRequestDTO.getPaymentGateway()
        );
    }

    @PostMapping("/webhook")
    public boolean handleWebhook() {
        /**
         * 1. PaymentGate will send the webhook to this endpoint
         * 2. We will verify the webhook signature
         * 3. We will update the payment status in the database
         */
        return true;
    }
}
