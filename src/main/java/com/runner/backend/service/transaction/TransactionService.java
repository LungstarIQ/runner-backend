package com.runner.backend.service.transaction;

import com.runner.backend.model.TransactionModel;

import java.util.List;
import java.util.UUID;

public interface TransactionService {
    List<TransactionModel> findByErrandId(UUID errandId);
}
