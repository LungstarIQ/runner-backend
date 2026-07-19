package com.runner.backend.controller;

import com.runner.backend.config.CurrentUserHolder;
import com.runner.backend.enums.Event;
import com.runner.backend.enums.ErrandCategory;
import com.runner.backend.enums.PaymentMethod;
import com.runner.backend.model.Errand;
import com.runner.backend.model.Payment;
import com.runner.backend.service.errand.ErrandService;
import com.runner.backend.service.payment.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/errands")
@RequiredArgsConstructor
public class ErrandController {

    private final ErrandService errandService;
    private final PaymentService paymentService;
    private final CurrentUserHolder currentUserHolder;

    @GetMapping
    public List<Errand> getFeed(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam(defaultValue = "10") double radiusKm,
            @RequestParam(required = false) ErrandCategory category) {
        return errandService.getFeed(lat, lng, radiusKm, category);
    }

    @GetMapping("/{id}")
    public Errand getById(@PathVariable Long id) {
        return errandService.getById(id);
    }

    @PostMapping
    public Errand create(@RequestBody Errand errand) {
        Errand created = errandService.create(errand, currentUserHolder.getFirebaseUid());

        Payment payment = new Payment();
        payment.setAmount(created.getFare());
        payment.setMethod(errand.getPaymentMethod() != null ? errand.getPaymentMethod() : PaymentMethod.CASH);
        paymentService.createForErrand(created.getErrandId(), payment);

        return created;
    }

    @PostMapping("/{id}/claim")
    public Errand claim(@PathVariable Long id) {
        return errandService.claim(id, currentUserHolder.getFirebaseUid());
    }

    @PostMapping("/{id}/status")
    public Errand transition(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Event event = Event.valueOf(body.get("event"));
        return errandService.transition(id, event, currentUserHolder.getFirebaseUid());
    }
}