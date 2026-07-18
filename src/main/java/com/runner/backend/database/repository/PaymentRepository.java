package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbPayment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<DbPayment, Long> {
    Optional<DbPayment> findByErrand_ErrandId(Long errandId);
}
