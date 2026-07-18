package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbUser;
import com.runner.backend.database.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class DbUserService {

    private final UserRepository userRepository;

    public DbUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public DbUser saveUser(DbUser dbUser) {
        return userRepository.save(dbUser);
    }

    public DbUser getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public Optional<DbUser> getByFirebaseUid(String firebaseUid) {
        return userRepository.findByFirebaseUid(firebaseUid);
    }

    // Same bounding-box + Haversine approach as DbErrandService.findNearby
    // -- kept consistent rather than introducing a second distance
    // strategy for what's conceptually the same problem.
    public List<DbUser> findNearbyRunners(double lat, double lng, double radiusKm) {
        double latDelta = radiusKm / 111.0;
        double lngDelta = radiusKm / (111.0 * Math.cos(Math.toRadians(lat)));

        List<DbUser> candidates = userRepository.findByAvailableTrueAndHomeAddress_LatBetweenAndHomeAddress_LngBetween(
                lat - latDelta, lat + latDelta, lng - lngDelta, lng + lngDelta);

        return candidates.stream()
                .filter(u -> u.getHomeAddress() != null)
                .sorted(Comparator.comparingDouble(u -> DbErrandService.distanceKm(
                        lat, lng, u.getHomeAddress().getLat(), u.getHomeAddress().getLng())))
                .toList();
    }
}
