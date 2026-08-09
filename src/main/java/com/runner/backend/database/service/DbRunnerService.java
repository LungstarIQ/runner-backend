package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbBankAccount;
import com.runner.backend.database.entity.DbReview;
import com.runner.backend.database.entity.DbRunner;
import com.runner.backend.database.repository.ReviewRepository;
import com.runner.backend.database.repository.RunnerRepository;
import com.runner.backend.exception.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DbRunnerService {

    private final RunnerRepository runnerRepository;
    private final ReviewRepository reviewRepository;

    @Transactional
    public DbRunner create(DbRunner runner) {
        DbBankAccount account = new DbBankAccount();
        account.setBalance(BigDecimal.ZERO);
        account.setRunner(runner);
        runner.setBankAccount(account);
        return runnerRepository.save(runner);
    }

    public DbRunner findById(UUID id) {
        return runnerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Runner not found: " + id));
    }

    @Transactional
    public DbRunner save(DbRunner runner) {
        return runnerRepository.save(runner);
    }

    @Transactional
    public void recomputeRating(UUID runnerId) {
        DbRunner runner = findById(runnerId);
        List<DbReview> reviews = reviewRepository.findByErrandRunnerId(runnerId);
        if (reviews.isEmpty()) return;
        double avg = reviews.stream().mapToInt(DbReview::getRating).average().orElse(5.0);
        runner.setRating(Math.round(avg * 10.0) / 10.0);
    }
}
