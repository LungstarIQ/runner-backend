package com.runner.backend.service.payment;

import com.runner.backend.model.Payment;

public interface PaymentService {
    Payment createForErrand(Long errandId, Payment payment);
    Payment markPaid(Long errandId);
    Payment getForErrand(Long errandId);
}
