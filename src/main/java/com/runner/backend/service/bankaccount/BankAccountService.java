package com.runner.backend.service.bankaccount;

import com.runner.backend.model.BankAccountModel;

import java.math.BigDecimal;
import java.util.UUID;

public interface BankAccountService {
    BankAccountModel findById(UUID id);
    BankAccountModel deposit(UUID id, BigDecimal amount);
    BankAccountModel withdraw(UUID id, BigDecimal amount);
}
