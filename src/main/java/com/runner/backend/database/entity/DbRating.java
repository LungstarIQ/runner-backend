package com.runner.backend.database.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter
@Setter
@Table(name = "db_rating")
public class DbRating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ratingId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "errand_id")
    private DbErrand errand;

    @ManyToOne(optional = false)
    @JoinColumn(name = "rater_id")
    private DbUser rater;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ratee_id")
    private DbUser ratee;

    private int stars; // 1-5, validated in the service layer not the entity
    private String comment;
    private Instant createdAt = Instant.now();
}
