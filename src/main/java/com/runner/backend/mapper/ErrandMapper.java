package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.service.DbErrandService;
import com.runner.backend.model.Errand;

import java.util.Objects;

public class ErrandMapper {

    public static DbErrand convertToDbErrand(Errand errand) {
        if (Objects.isNull(errand)) return null;
        DbErrand dbErrand = new DbErrand();
        dbErrand.setErrandId(errand.getErrandId());
        dbErrand.setTitle(errand.getTitle());
        dbErrand.setDescription(errand.getDescription());
        dbErrand.setCategory(errand.getCategory());
        dbErrand.setPickupAddress(AddressMapper.convertToDbAddress(errand.getPickupAddress()));
        dbErrand.setDropoffAddress(AddressMapper.convertToDbAddress(errand.getDropoffAddress()));
        dbErrand.setFare(errand.getFare());
        dbErrand.setStatus(errand.getStatus());
        dbErrand.setPoster(UserMapper.convertToDbUser(errand.getPoster()));
        if (errand.getRunner() != null) {
            dbErrand.setRunner(UserMapper.convertToDbUser(errand.getRunner()));
        }
        dbErrand.setClaimedAt(errand.getClaimedAt());
        dbErrand.setDeliveredAt(errand.getDeliveredAt());
        dbErrand.setDeadlineAt(errand.getDeadlineAt());
        return dbErrand;
    }

    public static Errand convertToErrand(DbErrand dbErrand) {
        if (Objects.isNull(dbErrand)) return null;
        Errand errand = new Errand();
        errand.setErrandId(dbErrand.getErrandId());
        errand.setTitle(dbErrand.getTitle());
        errand.setDescription(dbErrand.getDescription());
        errand.setCategory(dbErrand.getCategory());
        errand.setPickupAddress(AddressMapper.convertToAddress(dbErrand.getPickupAddress()));
        errand.setDropoffAddress(AddressMapper.convertToAddress(dbErrand.getDropoffAddress()));
        errand.setFare(dbErrand.getFare());
        errand.setStatus(dbErrand.getStatus());
        errand.setPoster(UserMapper.convertToAppUser(dbErrand.getPoster()));
        if (dbErrand.getRunner() != null) {
            errand.setRunner(UserMapper.convertToAppUser(dbErrand.getRunner()));
        }
        errand.setCreatedAt(dbErrand.getCreatedAt());
        errand.setClaimedAt(dbErrand.getClaimedAt());
        errand.setDeliveredAt(dbErrand.getDeliveredAt());
        errand.setDeadlineAt(dbErrand.getDeadlineAt());
        return errand;
    }

    // Convenience for the feed endpoint, which needs distanceKm populated
    // per result -- kept out of the plain convertToErrand so that method
    // stays a pure 1:1 mapping.
    public static Errand convertToErrandWithDistance(DbErrand dbErrand, double fromLat, double fromLng) {
        Errand errand = convertToErrand(dbErrand);
        if (dbErrand.getPickupAddress() != null) {
            errand.setDistanceKm(DbErrandService.distanceKm(
                    fromLat, fromLng, dbErrand.getPickupAddress().getLat(), dbErrand.getPickupAddress().getLng()));
        }
        return errand;
    }
}
