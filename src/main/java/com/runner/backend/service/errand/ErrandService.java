package com.runner.backend.service.errand;

import com.runner.backend.enums.Event;
import com.runner.backend.enums.ErrandCategory;
import com.runner.backend.model.Errand;

import java.util.List;

public interface ErrandService {
    Errand create(Errand errand, String posterFirebaseUid);
    Errand getById(Long id);
    List<Errand> getFeed(double lat, double lng, double radiusKm, ErrandCategory category);
    Errand claim(Long errandId, String runnerFirebaseUid);
    Errand transition(Long errandId, Event event, String actorFirebaseUid);
}
