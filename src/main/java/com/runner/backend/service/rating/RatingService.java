package com.runner.backend.service.rating;

import com.runner.backend.model.Rating;

public interface RatingService {
    Rating submit(Long errandId, String raterFirebaseUid, String rateeFirebaseUid, int stars, String comment);
}
