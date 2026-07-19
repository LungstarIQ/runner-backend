package com.runner.backend.controller;

import com.runner.backend.model.Payment;
import com.runner.backend.service.payment.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/errands/{errandId}/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @GetMapping
    public Payment get(@PathVariable Long errandId) {
        return paymentService.getForErrand(errandId);
    }
    @PostMapping("/confirm")
    public Payment confirm(@PathVariable Long errandId) {
        return paymentService.markPaid(errandId);
    }
}
