package com.runner.backend.service.review;

import com.runner.backend.model.ReviewModel;

import java.util.UUID;

public interface ReviewService {
    ReviewModel create(UUID errandId, ReviewModel model);
}