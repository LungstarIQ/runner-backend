package com.runner.backend.database.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "reviews")
public class DbReview extends DbBaseEntity {

    @OneToOne(optional = false)
    @JoinColumn(name = "errand_id")
    private DbErrand errand;

    @Column(nullable = false)
    private Integer rating;

    private String comment;
}