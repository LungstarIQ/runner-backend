package com.runner.backend.controller;

import com.runner.backend.model.AppUser;
import com.runner.backend.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/runners")
@RequiredArgsConstructor
public class RunnerController {

    private final UserService userService;

    @GetMapping
    public List<AppUser> nearby(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam(defaultValue = "10") double radiusKm) {
        return userService.findNearbyRunners(lat, lng, radiusKm);
    }
}
