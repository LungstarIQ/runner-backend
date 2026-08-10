package com.runner.backend.service.bankaccount;

import com.runner.backend.database.service.DbBankAccountService;
import com.runner.backend.mapper.BankAccountMapper;
import com.runner.backend.model.BankAccountModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BankAccountServiceImpl implements BankAccountService {

    private final DbBankAccountService dbBankAccountService;

    @Override
    public BankAccountModel findById(UUID id) {
        return BankAccountMapper.toModel(dbBankAccountService.findById(id));
    }

    @Override
    public BankAccountModel deposit(UUID id, BigDecimal amount) {
        return BankAccountMapper.toModel(dbBankAccountService.deposit(id, amount));
    }

    @Override
    public BankAccountModel withdraw(UUID id, BigDecimal amount) {
        return BankAccountMapper.toModel(dbBankAccountService.withdraw(id, amount));
    }
}
