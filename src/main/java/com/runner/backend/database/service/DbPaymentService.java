package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbPayment;
import com.runner.backend.database.repository.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class DbPaymentService {

    private final PaymentRepository paymentRepository;

    public DbPaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public DbPayment save(DbPayment payment) {
        return paymentRepository.save(payment);
    }

    public DbPayment getForErrand(Long errandId) {
        return paymentRepository.findByErrand_ErrandId(errandId).orElse(null);
    }
}
