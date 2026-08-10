package com.runner.backend.service.review;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbReview;
import com.runner.backend.database.service.DbErrandService;
import com.runner.backend.database.service.DbReviewService;
import com.runner.backend.mapper.ReviewMapper;
import com.runner.backend.model.ReviewModel;
import com.runner.backend.util.ValidationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final DbReviewService dbReviewService;
    private final DbErrandService dbErrandService;

    @Override
    public ReviewModel create(UUID errandId, ReviewModel model) {
        ValidationUtils.requireNonNull(model.getRating(), "rating");
        if (model.getRating() < 1 || model.getRating() > 5) {
            throw new IllegalArgumentException("rating must be between 1 and 5");
        }
        DbErrand errand = dbErrandService.findById(errandId);
        DbReview review = dbReviewService.create(errand, model.getRating(), model.getComment());
        return ReviewMapper.toModel(review);
    }
}