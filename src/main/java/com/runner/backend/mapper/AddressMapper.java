package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbAddress;
import com.runner.backend.model.Address;

import java.util.Objects;

public class AddressMapper {

    public static DbAddress convertToDbAddress(Address address) {
        if (Objects.isNull(address)) return null;
        DbAddress dbAddress = new DbAddress();
        dbAddress.setAddressId(address.getAddressId());
        dbAddress.setLine1(address.getLine1());
        dbAddress.setSuburb(address.getSuburb());
        dbAddress.setCity(address.getCity());
        dbAddress.setProvince(address.getProvince());
        dbAddress.setPostalCode(address.getPostalCode());
        dbAddress.setLat(address.getLat());
        dbAddress.setLng(address.getLng());
        return dbAddress;
    }

    public static Address convertToAddress(DbAddress dbAddress) {
        if (Objects.isNull(dbAddress)) return null;
        Address address = new Address();
        address.setAddressId(dbAddress.getAddressId());
        address.setLine1(dbAddress.getLine1());
        address.setSuburb(dbAddress.getSuburb());
        address.setCity(dbAddress.getCity());
        address.setProvince(dbAddress.getProvince());
        address.setPostalCode(dbAddress.getPostalCode());
        address.setLat(dbAddress.getLat());
        address.setLng(dbAddress.getLng());
        return address;
    }
}
