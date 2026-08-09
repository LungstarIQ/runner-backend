package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbTransaction;
import com.runner.backend.database.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DbTransactionService {

    private final TransactionRepository transactionRepository;

    public List<DbTransaction> findByErrandId(UUID errandId) {
        return transactionRepository.findByErrandId(errandId);
    }
}
