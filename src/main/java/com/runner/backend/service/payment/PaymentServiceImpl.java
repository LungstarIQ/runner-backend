package com.runner.backend.service.payment;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbPayment;
import com.runner.backend.database.service.DbErrandService;
import com.runner.backend.database.service.DbPaymentService;
import com.runner.backend.enums.PaymentStatus;
import com.runner.backend.mapper.PaymentMapper;
import com.runner.backend.model.Payment;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final DbPaymentService dbPaymentService;
    private final DbErrandService dbErrandService;

    public PaymentServiceImpl(DbPaymentService dbPaymentService, DbErrandService dbErrandService) {
        this.dbPaymentService = dbPaymentService;
        this.dbErrandService = dbErrandService;
    }

    @Override
    public Payment createForErrand(Long errandId, Payment payment) {
        DbErrand dbErrand = dbErrandService.getErrandById(errandId);
        DbPayment dbPayment = PaymentMapper.convertToDbPayment(payment, dbErrand);
        dbPayment.setStatus(PaymentStatus.PENDING);
        dbPayment = dbPaymentService.save(dbPayment);
        return PaymentMapper.convertToPayment(dbPayment);
    }

    @Override
    public Payment markPaid(Long errandId) {
        DbPayment dbPayment = dbPaymentService.getForErrand(errandId);
        if (dbPayment == null) {
            throw new IllegalArgumentException("No payment found for errand " + errandId);
        }
        dbPayment.setStatus(PaymentStatus.PAID);
        dbPayment.setPaidAt(Instant.now());
        dbPayment = dbPaymentService.save(dbPayment);
        return PaymentMapper.convertToPayment(dbPayment);
    }

    @Override
    public Payment getForErrand(Long errandId) {
        return PaymentMapper.convertToPayment(dbPaymentService.getForErrand(errandId));
    }
}
