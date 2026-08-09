package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbWalletHistory;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface WalletHistoryRepository extends CrudRepository<DbWalletHistory, UUID> {
    List<DbWalletHistory> findByBankAccountIdOrderByCreatedAtDesc(UUID bankAccountId);
}