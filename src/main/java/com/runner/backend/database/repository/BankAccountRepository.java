package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbBankAccount;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface BankAccountRepository extends CrudRepository<DbBankAccount, UUID> {
}
