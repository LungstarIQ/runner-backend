package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbLocation;
import com.runner.backend.model.LocationModel;

public class LocationMapper {

    public static LocationModel toModel(DbLocation l) {
        if (l == null) return null;
        LocationModel m = new LocationModel();
        m.setId(l.getId());
        m.setLatitude(l.getLatitude());
        m.setLongitude(l.getLongitude());
        m.setAddressLine(l.getAddressLine());
        m.setSuburb(l.getSuburb());
        m.setCity(l.getCity());
        return m;
    }

    public static DbLocation toEntity(LocationModel m) {
        DbLocation l = new DbLocation();
        l.setLatitude(m.getLatitude());
        l.setLongitude(m.getLongitude());
        l.setAddressLine(m.getAddressLine());
        l.setSuburb(m.getSuburb());
        l.setCity(m.getCity());
        return l;
    }
}