package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.repository.ErrandRepository;
import com.runner.backend.enums.ErrandCategory;
import com.runner.backend.enums.State;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class DbErrandService {

    private final ErrandRepository errandRepository;

    public DbErrandService(ErrandRepository errandRepository) {
        this.errandRepository = errandRepository;
    }

    public DbErrand saveErrand(DbErrand dbErrand) {
        return errandRepository.save(dbErrand);
    }

    public DbErrand getErrandById(Long id) {
        return errandRepository.findById(id).orElse(null);
    }

    /**
     * Bounding box is a cheap SQL pre-filter; actual distance (and the
     * nearest-first sort) is computed here with Haversine rather than a
     * PostGIS/earthdistance extension -- deliberately, so the schema stays
     * portable and there's nothing extra to enable in Docker. Fine at
     * errand-board scale; revisit only if the feed query ever needs to
     * scan more than a few thousand candidate rows.
     */
    public List<DbErrand> findNearby(double lat, double lng, double radiusKm, ErrandCategory category) {
        double latDelta = radiusKm / 111.0; // ~111km per degree latitude
        double lngDelta = radiusKm / (111.0 * Math.cos(Math.toRadians(lat)));

        List<DbErrand> candidates = (category != null)
                ? errandRepository.findByStatusAndCategoryAndPickupAddress_LatBetweenAndPickupAddress_LngBetween(
                        State.POSTED, category, lat - latDelta, lat + latDelta, lng - lngDelta, lng + lngDelta)
                : errandRepository.findByStatusAndPickupAddress_LatBetweenAndPickupAddress_LngBetween(
                        State.POSTED, lat - latDelta, lat + latDelta, lng - lngDelta, lng + lngDelta);

        return candidates.stream()
                .filter(e -> e.getPickupAddress() != null)
                .sorted(Comparator.comparingDouble(e -> distanceKm(
                        lat, lng, e.getPickupAddress().getLat(), e.getPickupAddress().getLng())))
                .toList();
    }

    public static double distanceKm(double lat1, double lon1, double lat2, double lon2) {
        double r = 6371;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return r * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }
}
