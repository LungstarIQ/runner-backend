package com.runner.backend.model;

import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
public class CustomerModel {
    private UUID id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private UUID bankAccountId;
    private Instant createdAt;
}