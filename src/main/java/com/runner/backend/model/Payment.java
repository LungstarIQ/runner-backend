package com.runner.backend.model;

import com.runner.backend.enums.PaymentMethod;
import com.runner.backend.enums.PaymentStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
public class Payment {
    private Long paymentId;
    private Long errandId;
    private BigDecimal amount;
    private PaymentMethod method;
    private PaymentStatus status;
    private Instant paidAt;
}
