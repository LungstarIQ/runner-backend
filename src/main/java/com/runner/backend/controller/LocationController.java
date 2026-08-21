package com.runner.backend.controller;

import com.runner.backend.model.LocationModel;
import com.runner.backend.service.location.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/locations")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;

    @GetMapping("/{id}")
    public LocationModel get(@PathVariable UUID id) {
        return locationService.findById(id);
    }
}
