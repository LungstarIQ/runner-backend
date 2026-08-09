package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbBankAccount;
import com.runner.backend.database.entity.DbCustomer;
import com.runner.backend.database.repository.CustomerRepository;
import com.runner.backend.exception.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DbCustomerService {

    private final CustomerRepository customerRepository;

    @Transactional
    public DbCustomer create(DbCustomer customer) {
        DbBankAccount account = new DbBankAccount();
        account.setBalance(BigDecimal.ZERO);
        account.setCustomer(customer);
        customer.setBankAccount(account);
        return customerRepository.save(customer);
    }

    public DbCustomer findById(UUID id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found: " + id));
    }

    @Transactional
    public DbCustomer save(DbCustomer customer) {
        return customerRepository.save(customer);
    }
}