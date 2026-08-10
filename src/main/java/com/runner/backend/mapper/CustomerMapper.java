package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbCustomer;
import com.runner.backend.model.CustomerModel;

public class CustomerMapper {
    public static CustomerModel toModel(DbCustomer c) {
        CustomerModel m = new CustomerModel();
        m.setId(c.getId());
        m.setFullName(c.getFullName());
        m.setEmail(c.getEmail());
        m.setPhoneNumber(c.getPhoneNumber());
        m.setBankAccountId(c.getBankAccount() != null ? c.getBankAccount().getId() : null);
        m.setCreatedAt(c.getCreatedAt());
        return m;
    }

    public static DbCustomer toEntity(CustomerModel m) {
        DbCustomer c = new DbCustomer();
        c.setFullName(m.getFullName());
        c.setEmail(m.getEmail());
        c.setPhoneNumber(m.getPhoneNumber());
        return c;
    }
}