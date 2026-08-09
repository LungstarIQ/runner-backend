package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbCustomer;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;
import java.util.UUID;

public interface CustomerRepository extends CrudRepository<DbCustomer, UUID> {
    Optional<DbCustomer> findByEmail(String email);
}