package com.runner.backend.database.entity;

import com.runner.backend.enums.State;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter
@Setter
@Table(name = "db_errand_status_history")
public class DbErrandStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "errand_id")
    private DbErrand errand;

    @Enumerated(EnumType.STRING)
    private State fromStatus;

    @Enumerated(EnumType.STRING)
    private State toStatus;

    @ManyToOne
    @JoinColumn(name = "changed_by_id")
    private DbUser changedBy;

    private Instant changedAt = Instant.now();
    private String note;
}
