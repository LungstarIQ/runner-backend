package com.runner.backend.service.customer;

import com.runner.backend.database.entity.DbCustomer;
import com.runner.backend.database.service.DbCustomerService;
import com.runner.backend.mapper.CustomerMapper;
import com.runner.backend.model.CustomerModel;
import com.runner.backend.util.ValidationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final DbCustomerService dbCustomerService;

    @Override
    public CustomerModel create(CustomerModel model) {
        ValidationUtils.requireNonBlank(model.getFullName(), "fullName");
        ValidationUtils.requireNonBlank(model.getEmail(), "email");

        DbCustomer customer = CustomerMapper.toEntity(model);
        return CustomerMapper.toModel(dbCustomerService.create(customer));
    }

    @Override
    public CustomerModel findById(UUID id) {
        return CustomerMapper.toModel(dbCustomerService.findById(id));
    }

    @Override
    public CustomerModel update(UUID id, CustomerModel model) {
        DbCustomer customer = dbCustomerService.findById(id);
        if (model.getFullName() != null) customer.setFullName(model.getFullName());
        if (model.getPhoneNumber() != null) customer.setPhoneNumber(model.getPhoneNumber());
        return CustomerMapper.toModel(dbCustomerService.save(customer));
    }
}
