package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbTransaction;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface TransactionRepository extends CrudRepository<DbTransaction, UUID> {
    List<DbTransaction> findByErrandId(UUID errandId);
}