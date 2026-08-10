package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbBankAccount;
import com.runner.backend.model.BankAccountModel;

public class BankAccountMapper {

    public static BankAccountModel toModel(DbBankAccount a) {
        BankAccountModel m = new BankAccountModel();
        m.setId(a.getId());
        m.setBalance(a.getBalance());
        return m;
    }
}