package com.runner.backend.service.address;

import com.runner.backend.model.Address;

public interface AddressService {
    Address createAddress(Address address);
    Address getAddressById(Long id);
    Address updateAddress(Address address);
    Address deleteAddressById(Long id);
}
