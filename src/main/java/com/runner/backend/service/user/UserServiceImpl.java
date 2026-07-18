package com.runner.backend.service.user;

import com.runner.backend.database.entity.DbUser;
import com.runner.backend.database.service.DbUserService;
import com.runner.backend.enums.UserRole;
import com.runner.backend.enums.VerificationStatus;
import com.runner.backend.mapper.UserMapper;
import com.runner.backend.model.AppUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Backs POST /users/me. The frontend's AuthService calls this right after
 * Firebase phone auth succeeds -- first call for a given firebaseUid
 * creates the row, every call after that just returns it.
 */
@Service
@Slf4j
public class UserServiceImpl implements UserService {

    private final DbUserService dbUserService;

    public UserServiceImpl(DbUserService dbUserService) {
        this.dbUserService = dbUserService;
    }

    @Override
    public AppUser getOrCreateByFirebaseUid(String firebaseUid, String phone, String email) {
        return dbUserService.getByFirebaseUid(firebaseUid)
                .map(UserMapper::convertToAppUser)
                .orElseGet(() -> {
                    DbUser dbUser = new DbUser();
                    dbUser.setFirebaseUid(firebaseUid);
                    dbUser.setPhone(phone);
                    dbUser.setEmail(email);
                    dbUser.setFullName("New Runner user");
                    dbUser.setRole(UserRole.BOTH);
                    dbUser.setVerificationStatus(VerificationStatus.UNVERIFIED);
                    dbUser.setCompletedErrandsCount(0);
                    dbUser.setAvailable(true);
                    dbUser = dbUserService.saveUser(dbUser);
                    log.info("Created new user for firebaseUid {}", firebaseUid);
                    return UserMapper.convertToAppUser(dbUser);
                });
    }

    @Override
    public AppUser getById(Long id) {
        return UserMapper.convertToAppUser(dbUserService.getUserById(id));
    }

    @Override
    public List<AppUser> findNearbyRunners(double lat, double lng, double radiusKm) {
        return dbUserService.findNearbyRunners(lat, lng, radiusKm).stream()
                .map(UserMapper::convertToAppUser)
                .collect(Collectors.toList());
    }
}
