package com.runner.backend.model;

import com.runner.backend.enums.TransportMode;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
public class RunnerModel {
    private UUID id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private TransportMode transportMode;
    private Double rating;
    private UUID bankAccountId;
    private LocationModel location;
    private Instant createdAt;
}