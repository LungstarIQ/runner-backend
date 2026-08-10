package com.runner.backend.service.location;

import com.runner.backend.database.service.DbLocationService;
import com.runner.backend.mapper.LocationMapper;
import com.runner.backend.model.LocationModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LocationServiceImpl implements LocationService {

    private final DbLocationService dbLocationService;

    @Override
    public LocationModel findById(UUID id) {
        return LocationMapper.toModel(dbLocationService.findById(id));
    }
}