package com.example.paymentservice.model;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

import java.util.Date;

@MappedSuperclass
public abstract class BaseClass {
    @Id
    private Long id;
    private Date createdAt;
    private Date lastUpdatedAt;
}
