package com.runner.backend.model;

import com.runner.backend.enums.ErrandCategory;
import com.runner.backend.enums.PaymentMethod;
import com.runner.backend.enums.State;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
public class Errand {
    private Long errandId;
    private AppUser poster;
    private AppUser runner;
    private String title;
    private String description;
    private ErrandCategory category;
    private Address pickupAddress;
    private Address dropoffAddress;
    private BigDecimal fare;
    private State status;
    private Double distanceKm; // populated by the feed query, never persisted
    private Instant createdAt;
    private Instant claimedAt;
    private Instant deliveredAt;
    private Instant deadlineAt;
    private PaymentMethod paymentMethod;
}
