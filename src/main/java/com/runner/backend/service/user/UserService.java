package com.runner.backend.service.user;

import com.runner.backend.model.AppUser;

import java.util.List;

public interface UserService {
    AppUser getOrCreateByFirebaseUid(String firebaseUid, String phone, String email);
    AppUser getById(Long id);
    List<AppUser> findNearbyRunners(double lat, double lng, double radiusKm);
}
