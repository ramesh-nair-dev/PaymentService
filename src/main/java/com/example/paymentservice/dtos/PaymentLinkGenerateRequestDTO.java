package com.example.paymentservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentLinkGenerateRequestDTO{
    private String email;
    private String phoneNumber;
    private Long amount;
    private String orderId;
    private String paymentGateway;
}


