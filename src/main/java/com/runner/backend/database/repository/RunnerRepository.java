package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbRunner;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;
import java.util.UUID;

public interface RunnerRepository extends CrudRepository<DbRunner, UUID> {
    Optional<DbRunner> findByEmail(String email);
}
