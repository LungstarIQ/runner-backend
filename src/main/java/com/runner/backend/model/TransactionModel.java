package com.runner.backend.model;

import com.runner.backend.enums.TransactionType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
public class TransactionModel {
    private UUID id;
    private UUID errandId;
    private UUID senderAccountId;
    private UUID receiverAccountId;
    private BigDecimal amount;
    private TransactionType type;
    private Instant createdAt;
}