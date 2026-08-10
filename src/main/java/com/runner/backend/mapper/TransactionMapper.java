package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbTransaction;
import com.runner.backend.model.TransactionModel;

public class TransactionMapper {

    public static TransactionModel toModel(DbTransaction t) {
        TransactionModel m = new TransactionModel();
        m.setId(t.getId());
        m.setErrandId(t.getErrand() != null ? t.getErrand().getId() : null);
        m.setSenderAccountId(t.getSenderAccount() != null ? t.getSenderAccount().getId() : null);
        m.setReceiverAccountId(t.getReceiverAccount() != null ? t.getReceiverAccount().getId() : null);
        m.setAmount(t.getAmount());
        m.setType(t.getType());
        m.setCreatedAt(t.getCreatedAt());
        return m;
    }
}