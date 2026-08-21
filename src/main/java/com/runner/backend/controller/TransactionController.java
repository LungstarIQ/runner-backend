package com.runner.backend.controller;

import com.runner.backend.model.TransactionModel;
import com.runner.backend.service.transaction.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/errands/{errandId}/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping
    public List<TransactionModel> list(@PathVariable UUID errandId) {
        return transactionService.findByErrandId(errandId);
    }
}