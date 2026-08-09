package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.enums.ErrandStatus;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface ErrandRepository extends CrudRepository<DbErrand, UUID> {
    List<DbErrand> findByStatus(ErrandStatus status);
    List<DbErrand> findByCustomerId(UUID customerId);
    List<DbErrand> findByRunnerId(UUID runnerId);
}
