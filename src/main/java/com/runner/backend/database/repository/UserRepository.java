package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<DbUser, Long> {
    Optional<DbUser> findByFirebaseUid(String firebaseUid);

    List<DbUser> findByAvailableTrueAndHomeAddress_LatBetweenAndHomeAddress_LngBetween(
            Double latMin, Double latMax, Double lngMin, Double lngMax);
}
