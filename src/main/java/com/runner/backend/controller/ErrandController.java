package com.runner.backend.controller;

import com.runner.backend.config.CurrentUserHolder;
import com.runner.backend.enums.Event;
import com.runner.backend.enums.ErrandCategory;
import com.runner.backend.model.Errand;
import com.runner.backend.service.errand.ErrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/errands")
@RequiredArgsConstructor
public class ErrandController {

    private final ErrandService errandService;
    private final CurrentUserHolder currentUserHolder;

    @GetMapping
    public List<Errand> getFeed(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam(defaultValue = "10") double radiusKm,
            @RequestParam(required = false) ErrandCategory category) {
        return errandService.getFeed(lat, lng, radiusKm, category);
    }

    @GetMapping("/{id}")
    public Errand getById(@PathVariable Long id) {
        return errandService.getById(id);
    }

    @PostMapping
    public Errand create(@RequestBody Errand errand) {
        return errandService.create(errand, currentUserHolder.getFirebaseUid());
    }

    @PostMapping("/{id}/claim")
    public Errand claim(@PathVariable Long id) {
        return errandService.claim(id, currentUserHolder.getFirebaseUid());
    }

    // NOTE for the Angular side: ErrandService.transition() currently
    // sends { status: target } (a target State). This endpoint expects
    // { event: "DELIVER" } instead -- an Event, not a target State.
    // A target state alone is ambiguous-by-construction once a state has
    // more than one outgoing edge (e.g. EN_ROUTE can go to DELIVERED via
    // DELIVER or to DISPUTED via RAISE_DISPUTE) -- the event says exactly
    // which transition was intended, the resulting state doesn't. Worth
    // updating the frontend call to send the event name before you wire
    // this up in Postman.
    @PostMapping("/{id}/status")
    public Errand transition(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Event event = Event.valueOf(body.get("event"));
        return errandService.transition(id, event, currentUserHolder.getFirebaseUid());
    }
}
