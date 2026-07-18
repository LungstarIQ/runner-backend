package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbRating;
import com.runner.backend.database.entity.DbUser;
import com.runner.backend.model.Rating;

import java.util.Objects;

public class RatingMapper {

    public static DbRating convertToDbRating(Rating rating, DbErrand errand, DbUser rater, DbUser ratee) {
        if (Objects.isNull(rating)) return null;
        DbRating dbRating = new DbRating();
        dbRating.setRatingId(rating.getRatingId());
        dbRating.setErrand(errand);
        dbRating.setRater(rater);
        dbRating.setRatee(ratee);
        dbRating.setStars(rating.getStars());
        dbRating.setComment(rating.getComment());
        return dbRating;
    }

    public static Rating convertToRating(DbRating dbRating) {
        if (Objects.isNull(dbRating)) return null;
        Rating rating = new Rating();
        rating.setRatingId(dbRating.getRatingId());
        rating.setErrandId(dbRating.getErrand().getErrandId());
        rating.setRaterId(String.valueOf(dbRating.getRater().getId()));
        rating.setRateeId(String.valueOf(dbRating.getRatee().getId()));
        rating.setStars(dbRating.getStars());
        rating.setComment(dbRating.getComment());
        rating.setCreatedAt(dbRating.getCreatedAt());
        return rating;
    }
}
