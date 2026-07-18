package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbRating;
import com.runner.backend.database.repository.RatingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DbRatingService {

    private final RatingRepository ratingRepository;

    public DbRatingService(RatingRepository ratingRepository) {
        this.ratingRepository = ratingRepository;
    }

    public DbRating save(DbRating rating) {
        return ratingRepository.save(rating);
    }

    public List<DbRating> getForRatee(Long userId) {
        return ratingRepository.findByRatee_Id(userId);
    }
}
