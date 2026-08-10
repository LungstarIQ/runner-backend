package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbRunner;
import com.runner.backend.model.RunnerModel;

public class RunnerMapper {

    public static RunnerModel toModel(DbRunner r) {
        RunnerModel m = new RunnerModel();
        m.setId(r.getId());
        m.setFullName(r.getFullName());
        m.setEmail(r.getEmail());
        m.setPhoneNumber(r.getPhoneNumber());
        m.setTransportMode(r.getTransportMode());
        m.setRating(r.getRating());
        m.setBankAccountId(r.getBankAccount() != null ? r.getBankAccount().getId() : null);
        m.setLocation(LocationMapper.toModel(r.getLocation()));
        m.setCreatedAt(r.getCreatedAt());
        return m;
    }

    public static DbRunner toEntity(RunnerModel m) {
        DbRunner r = new DbRunner();
        r.setFullName(m.getFullName());
        r.setEmail(m.getEmail());
        r.setPhoneNumber(m.getPhoneNumber());
        r.setTransportMode(m.getTransportMode());
        return r;
    }
}