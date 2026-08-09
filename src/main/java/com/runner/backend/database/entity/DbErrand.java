package com.runner.backend.database.entity;

import com.runner.backend.enums.ErrandStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "errands")
public class DbErrand extends DbBaseEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "customer_id")
    private DbCustomer customer;

    @ManyToOne
    @JoinColumn(name = "runner_id")
    private DbRunner runner;

    private String description;
    private String category;

    @Column(nullable = false)
    private BigDecimal payoutAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ErrandStatus status = ErrandStatus.POSTED;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "pickup_location_id")
    private DbLocation pickupLocation;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "dropoff_location_id")
    private DbLocation dropoffLocation;

    @OneToMany(mappedBy = "errand", cascade = CascadeType.ALL)
    private List<DbTransaction> transactions = new ArrayList<>();

    @OneToOne(mappedBy = "errand", cascade = CascadeType.ALL, orphanRemoval = true)
    private DbReview review;

    // Guards the ClaimErrand race — see DbErrandService.claim()
    @Version
    private Long version;
}