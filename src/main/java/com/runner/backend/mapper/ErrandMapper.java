package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.model.ErrandModel;

public class ErrandMapper {

    public static ErrandModel toModel(DbErrand e) {
        ErrandModel m = new ErrandModel();
        m.setId(e.getId());
        m.setCustomerId(e.getCustomer().getId());
        m.setRunnerId(e.getRunner() != null ? e.getRunner().getId() : null);
        m.setDescription(e.getDescription());
        m.setCategory(e.getCategory());
        m.setPayoutAmount(e.getPayoutAmount());
        m.setStatus(e.getStatus());
        m.setPickupLocation(LocationMapper.toModel(e.getPickupLocation()));
        m.setDropoffLocation(LocationMapper.toModel(e.getDropoffLocation()));
        m.setCreatedAt(e.getCreatedAt());
        return m;
    }
}