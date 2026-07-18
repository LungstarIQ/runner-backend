package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbPayment;
import com.runner.backend.model.Payment;

import java.util.Objects;

public class PaymentMapper {

    public static DbPayment convertToDbPayment(Payment payment, DbErrand errand) {
        if (Objects.isNull(payment)) return null;
        DbPayment dbPayment = new DbPayment();
        dbPayment.setPaymentId(payment.getPaymentId());
        dbPayment.setErrand(errand);
        dbPayment.setAmount(payment.getAmount());
        dbPayment.setMethod(payment.getMethod());
        dbPayment.setStatus(payment.getStatus());
        dbPayment.setPaidAt(payment.getPaidAt());
        return dbPayment;
    }

    public static Payment convertToPayment(DbPayment dbPayment) {
        if (Objects.isNull(dbPayment)) return null;
        Payment payment = new Payment();
        payment.setPaymentId(dbPayment.getPaymentId());
        payment.setErrandId(dbPayment.getErrand().getErrandId());
        payment.setAmount(dbPayment.getAmount());
        payment.setMethod(dbPayment.getMethod());
        payment.setStatus(dbPayment.getStatus());
        payment.setPaidAt(dbPayment.getPaidAt());
        return payment;
    }
}
