package com.runner.backend.service.address;

import com.runner.backend.database.entity.DbAddress;
import com.runner.backend.database.service.DbAddressService;
import com.runner.backend.mapper.AddressMapper;
import com.runner.backend.model.Address;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AddressServiceImpl implements AddressService {

    private final DbAddressService dbAddressService;

    public AddressServiceImpl(DbAddressService dbAddressService) {
        this.dbAddressService = dbAddressService;
    }

    @Override
    public Address createAddress(Address address) {
        DbAddress dbAddress = AddressMapper.convertToDbAddress(address);
        dbAddress = dbAddressService.saveAddress(dbAddress);
        address.setAddressId(dbAddress.getAddressId());
        return address;
    }

    @Override
    public Address getAddressById(Long id) {
        DbAddress dbAddress = dbAddressService.getAddressById(id);
        return AddressMapper.convertToAddress(dbAddress);
    }

    @Override
    public Address updateAddress(Address address) {
        DbAddress existing = dbAddressService.getAddressById(address.getAddressId());
        if (existing == null) {
            throw new IllegalArgumentException("Address " + address.getAddressId() + " not found");
        }
        if (address.getLine1() == null) address.setLine1(existing.getLine1());
        if (address.getSuburb() == null) address.setSuburb(existing.getSuburb());
        if (address.getCity() == null) address.setCity(existing.getCity());
        if (address.getProvince() == null) address.setProvince(existing.getProvince());
        if (address.getPostalCode() == null) address.setPostalCode(existing.getPostalCode());
        if (address.getLat() == null) address.setLat(existing.getLat());
        if (address.getLng() == null) address.setLng(existing.getLng());

        DbAddress dbAddress = AddressMapper.convertToDbAddress(address);
        dbAddressService.saveAddress(dbAddress);
        return address;
    }

    @Override
    public Address deleteAddressById(Long id) {
        DbAddress dbAddress = dbAddressService.getAddressById(id);
        Address address = AddressMapper.convertToAddress(dbAddress);
        dbAddressService.deleteAddressById(id);
        return address;
    }
}
