package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbReview;
import com.runner.backend.database.repository.ReviewRepository;
import com.runner.backend.enums.ErrandStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class DbReviewService {

    private final ReviewRepository reviewRepository;

    @Transactional
    public DbReview create(DbErrand errand, Integer rating, String comment) {
        if (errand.getStatus() != ErrandStatus.COMPLETED) {
            throw new IllegalStateException("Can only review a completed errand");
        }
        DbReview review = new DbReview();
        review.setErrand(errand);
        review.setRating(rating);
        review.setComment(comment);
        return reviewRepository.save(review);
    }
}