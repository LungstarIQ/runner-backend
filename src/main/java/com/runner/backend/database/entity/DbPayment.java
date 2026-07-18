package com.runner.backend.database.entity;

import com.runner.backend.enums.PaymentMethod;
import com.runner.backend.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Getter
@Setter
@Table(name = "db_payment")
public class DbPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    // One payment per errand -- OneToOne with the FK living here, owning side
    @OneToOne(optional = false)
    @JoinColumn(name = "errand_id", unique = true)
    private DbErrand errand;

    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private PaymentMethod method;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status = PaymentStatus.PENDING;

    private Instant paidAt;
}
