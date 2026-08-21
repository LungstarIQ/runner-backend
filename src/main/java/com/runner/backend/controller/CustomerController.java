package com.runner.backend.controller;

import com.runner.backend.model.CustomerModel;
import com.runner.backend.service.customer.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public CustomerModel create(@RequestBody CustomerModel model) {
        return customerService.create(model);
    }

    @GetMapping("/{id}")
    public CustomerModel get(@PathVariable UUID id) {
        return customerService.findById(id);
    }

    @PutMapping("/{id}")
    public CustomerModel update(@PathVariable UUID id, @RequestBody CustomerModel model) {
        return customerService.update(id, model);
    }
}
