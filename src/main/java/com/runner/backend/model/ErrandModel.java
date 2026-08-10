package com.runner.backend.model;

import com.runner.backend.enums.ErrandStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
public class ErrandModel {
    private UUID id;
    private UUID customerId;
    private UUID runnerId;
    private String description;
    private String category;
    private BigDecimal payoutAmount;
    private ErrandStatus status;
    private LocationModel pickupLocation;
    private LocationModel dropoffLocation;
    private Instant createdAt;
}