package com.example.paymentservice.model;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Payment extends BaseClass{
    private String orderId;
    private String paymentGateway;
    private PaymentStatus paymentStatus;
    private String paymentLink;
    private Long amount;
    private String email;
    private String phoneNumber;
    private String transactionId;
    private String userName;
}
