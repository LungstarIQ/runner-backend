package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbLocation;
import com.runner.backend.database.repository.LocationRepository;
import com.runner.backend.exception.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DbLocationService {

    private final LocationRepository locationRepository;

    public DbLocation save(DbLocation location) {
        return locationRepository.save(location);
    }

    public DbLocation findById(UUID id) {
        return locationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Location not found: " + id));
    }
}