package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbAddress;
import com.runner.backend.database.repository.AddressRepository;
import org.springframework.stereotype.Service;

@Service
public class DbAddressService {

    private final AddressRepository addressRepository;

    public DbAddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    public DbAddress saveAddress(DbAddress dbAddress) {
        return addressRepository.save(dbAddress);
    }

    public DbAddress getAddressById(Long id) {
        return addressRepository.findById(id).orElse(null);
    }

    public void deleteAddressById(Long id) {
        addressRepository.deleteById(id);
    }
}
