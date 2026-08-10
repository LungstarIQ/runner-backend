package com.runner.backend.service.location;

import com.runner.backend.model.LocationModel;

import java.util.UUID;

public interface LocationService {
    LocationModel findById(UUID id);
}