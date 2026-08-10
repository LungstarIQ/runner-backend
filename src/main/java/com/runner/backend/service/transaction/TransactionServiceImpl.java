package com.runner.backend.service.transaction;

import com.runner.backend.database.service.DbTransactionService;
import com.runner.backend.mapper.TransactionMapper;
import com.runner.backend.model.TransactionModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final DbTransactionService dbTransactionService;

    @Override
    public List<TransactionModel> findByErrandId(UUID errandId) {
        return dbTransactionService.findByErrandId(errandId).stream()
                .map(TransactionMapper::toModel)
                .toList();
    }
}
