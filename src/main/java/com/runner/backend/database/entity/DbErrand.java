package com.runner.backend.database.entity;

import com.runner.backend.enums.ErrandCategory;
import com.runner.backend.enums.State;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Getter
@Setter
@Table(name = "db_errand")
public class DbErrand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long errandId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "poster_id")
    private DbUser poster;

    @ManyToOne
    @JoinColumn(name = "runner_id")
    private DbUser runner; // null until claimed

    private String title;

    @Column(length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    private ErrandCategory category;

    // Own row each -- not shared/interned -- since a pickup address for
    // one errand is meaningless to reuse on another.
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "pickup_address_id")
    private DbAddress pickupAddress;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "dropoff_address_id")
    private DbAddress dropoffAddress;

    private BigDecimal fare;

    @Enumerated(EnumType.STRING)
    private State status = State.POSTED;

    private Instant createdAt = Instant.now();
    private Instant claimedAt;
    private Instant deliveredAt;
    private Instant deadlineAt;
}
