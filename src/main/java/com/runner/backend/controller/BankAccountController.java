package com.runner.backend.controller;

import com.runner.backend.model.BankAccountModel;
import com.runner.backend.service.bankaccount.BankAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.UUID;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/bank-accounts")
@RequiredArgsConstructor
public class BankAccountController {

    private final BankAccountService bankAccountService;

    @GetMapping("/{id}")
    public BankAccountModel get(@PathVariable UUID id) {
        return bankAccountService.findById(id);
    }

    @PostMapping("/{id}/deposit")
    public BankAccountModel deposit(@PathVariable UUID id, @RequestParam BigDecimal amount) {
        return bankAccountService.deposit(id, amount);
    }

    @PostMapping("/{id}/withdraw")
    public BankAccountModel withdraw(@PathVariable UUID id, @RequestParam BigDecimal amount) {
        return bankAccountService.withdraw(id, amount);
    }
}
