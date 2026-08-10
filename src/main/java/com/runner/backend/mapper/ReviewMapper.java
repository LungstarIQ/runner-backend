package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbReview;
import com.runner.backend.model.ReviewModel;

public class ReviewMapper {

    public static ReviewModel toModel(DbReview r) {
        ReviewModel m = new ReviewModel();
        m.setId(r.getId());
        m.setErrandId(r.getErrand().getId());
        m.setRating(r.getRating());
        m.setComment(r.getComment());
        return m;
    }
}