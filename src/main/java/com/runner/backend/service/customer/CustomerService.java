package com.runner.backend.service.customer;

import com.runner.backend.model.CustomerModel;

import java.util.UUID;

public interface CustomerService {
    CustomerModel create(CustomerModel model);
    CustomerModel findById(UUID id);
    CustomerModel update(UUID id, CustomerModel model);
}