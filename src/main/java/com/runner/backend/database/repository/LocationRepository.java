package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbLocation;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface LocationRepository extends CrudRepository<DbLocation, UUID> {
}