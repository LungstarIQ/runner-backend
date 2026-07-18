package com.runner.backend.service.rating;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbRating;
import com.runner.backend.database.entity.DbUser;
import com.runner.backend.database.repository.RatingRepository;
import com.runner.backend.database.service.DbErrandService;
import com.runner.backend.database.service.DbRatingService;
import com.runner.backend.database.service.DbUserService;
import com.runner.backend.mapper.RatingMapper;
import com.runner.backend.model.Rating;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingServiceImpl implements RatingService {

    private final DbRatingService dbRatingService;
    private final DbErrandService dbErrandService;
    private final DbUserService dbUserService;
    private final RatingRepository ratingRepository;

    public RatingServiceImpl(DbRatingService dbRatingService, DbErrandService dbErrandService,
                              DbUserService dbUserService, RatingRepository ratingRepository) {
        this.dbRatingService = dbRatingService;
        this.dbErrandService = dbErrandService;
        this.dbUserService = dbUserService;
        this.ratingRepository = ratingRepository;
    }

    @Override
    public Rating submit(Long errandId, String raterFirebaseUid, String rateeFirebaseUid, int stars, String comment) {
        if (stars < 1 || stars > 5) {
            throw new IllegalArgumentException("stars must be between 1 and 5");
        }
        DbErrand errand = dbErrandService.getErrandById(errandId);
        DbUser rater = dbUserService.getByFirebaseUid(raterFirebaseUid).orElseThrow();
        DbUser ratee = dbUserService.getByFirebaseUid(rateeFirebaseUid).orElseThrow();

        Rating ratingDto = new Rating();
        ratingDto.setStars(stars);
        ratingDto.setComment(comment);

        DbRating dbRating = RatingMapper.convertToDbRating(ratingDto, errand, rater, ratee);
        dbRating = dbRatingService.save(dbRating);

        recalculateRatingAvg(ratee);

        return RatingMapper.convertToRating(dbRating);
    }

    private void recalculateRatingAvg(DbUser ratee) {
        List<DbRating> allRatings = dbRatingService.getForRatee(ratee.getId());
        double avg = allRatings.stream().mapToInt(DbRating::getStars).average().orElse(0.0);
        ratee.setRatingAvg(avg);
        dbUserService.saveUser(ratee);
    }
}
