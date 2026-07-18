package com.runner.backend.service.errand;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbUser;
import com.runner.backend.database.service.DbErrandService;
import com.runner.backend.database.service.DbUserService;
import com.runner.backend.enums.Event;
import com.runner.backend.enums.ErrandCategory;
import com.runner.backend.enums.State;
import com.runner.backend.mapper.ErrandMapper;
import com.runner.backend.model.Errand;
import com.runner.backend.service.event.EventService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ErrandServiceImpl implements ErrandService {

    private final DbErrandService dbErrandService;
    private final DbUserService dbUserService;
    private final EventService eventService;

    public ErrandServiceImpl(DbErrandService dbErrandService, DbUserService dbUserService, EventService eventService) {
        this.dbErrandService = dbErrandService;
        this.dbUserService = dbUserService;
        this.eventService = eventService;
    }

    @Override
    public Errand create(Errand errand, String posterFirebaseUid) {
        DbUser poster = dbUserService.getByFirebaseUid(posterFirebaseUid)
                .orElseThrow(() -> new IllegalArgumentException("Unknown user"));

        DbErrand dbErrand = ErrandMapper.convertToDbErrand(errand);
        dbErrand.setPoster(poster);
        dbErrand.setRunner(null);
        dbErrand.setStatus(State.POSTED);
        dbErrand = dbErrandService.saveErrand(dbErrand);

        return ErrandMapper.convertToErrand(dbErrand);
    }

    @Override
    public Errand getById(Long id) {
        return ErrandMapper.convertToErrand(dbErrandService.getErrandById(id));
    }

    @Override
    public List<Errand> getFeed(double lat, double lng, double radiusKm, ErrandCategory category) {
        return dbErrandService.findNearby(lat, lng, radiusKm, category).stream()
                .map(dbErrand -> ErrandMapper.convertToErrandWithDistance(dbErrand, lat, lng))
                .collect(Collectors.toList());
    }

    @Override
    public Errand claim(Long errandId, String runnerFirebaseUid) {
        DbErrand dbErrand = dbErrandService.getErrandById(errandId);
        if (dbErrand == null) {
            throw new IllegalArgumentException("Errand " + errandId + " not found");
        }
        DbUser runner = dbUserService.getByFirebaseUid(runnerFirebaseUid)
                .orElseThrow(() -> new IllegalArgumentException("Unknown user"));

        dbErrand.setRunner(runner);
        dbErrandService.saveErrand(dbErrand);

        eventService.processEvent(Event.CLAIM, dbErrand, runner);
        return ErrandMapper.convertToErrand(dbErrandService.getErrandById(errandId));
    }

    @Override
    public Errand transition(Long errandId, Event event, String actorFirebaseUid) {
        DbErrand dbErrand = dbErrandService.getErrandById(errandId);
        if (dbErrand == null) {
            throw new IllegalArgumentException("Errand " + errandId + " not found");
        }
        DbUser actor = dbUserService.getByFirebaseUid(actorFirebaseUid)
                .orElseThrow(() -> new IllegalArgumentException("Unknown user"));

        eventService.processEvent(event, dbErrand, actor);
        return ErrandMapper.convertToErrand(dbErrandService.getErrandById(errandId));
    }
}
