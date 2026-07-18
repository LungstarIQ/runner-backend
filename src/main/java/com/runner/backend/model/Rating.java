package com.runner.backend.model;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class Rating {
    private Long ratingId;
    private Long errandId;
    private String raterId;
    private String rateeId;
    private int stars;
    private String comment;
    private Instant createdAt;
}
