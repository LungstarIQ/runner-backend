package com.runner.backend.model;

import lombok.Data;

import java.util.UUID;

@Data
public class ReviewModel {
    private UUID id;
    private UUID errandId;
    private Integer rating;
    private String comment;
}