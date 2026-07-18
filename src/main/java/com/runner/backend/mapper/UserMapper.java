package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbUser;
import com.runner.backend.model.AppUser;

import java.util.Objects;

public class UserMapper {

    public static DbUser convertToDbUser(AppUser user) {
        if (Objects.isNull(user)) return null;
        DbUser dbUser = new DbUser();
        if (user.getId() != null) {
            dbUser.setId(Long.valueOf(user.getId()));
        }
        dbUser.setFirebaseUid(user.getFirebaseUid());
        dbUser.setEmail(user.getEmail());
        dbUser.setPhone(user.getPhone());
        dbUser.setFullName(user.getFullName());
        dbUser.setAvatarUrl(user.getAvatarUrl());
        dbUser.setRole(user.getRole());
        dbUser.setVerificationStatus(user.getVerificationStatus());
        dbUser.setTransportMode(user.getTransportMode());
        dbUser.setBio(user.getBio());
        dbUser.setRatingAvg(user.getRatingAvg());
        dbUser.setCompletedErrandsCount(user.getCompletedErrandsCount());
        dbUser.setAvailable(user.isAvailable());
        dbUser.setHomeAddress(AddressMapper.convertToDbAddress(user.getHomeAddress()));
        return dbUser;
    }

    public static AppUser convertToAppUser(DbUser dbUser) {
        if (Objects.isNull(dbUser)) return null;
        AppUser user = new AppUser();
        user.setId(String.valueOf(dbUser.getId()));
        user.setFirebaseUid(dbUser.getFirebaseUid());
        user.setEmail(dbUser.getEmail());
        user.setPhone(dbUser.getPhone());
        user.setFullName(dbUser.getFullName());
        user.setAvatarUrl(dbUser.getAvatarUrl());
        user.setRole(dbUser.getRole());
        user.setVerificationStatus(dbUser.getVerificationStatus());
        user.setTransportMode(dbUser.getTransportMode());
        user.setBio(dbUser.getBio());
        user.setRatingAvg(dbUser.getRatingAvg());
        user.setCompletedErrandsCount(dbUser.getCompletedErrandsCount());
        user.setAvailable(dbUser.isAvailable());
        if (dbUser.getHomeAddress() != null) {
            user.setHomeAddress(AddressMapper.convertToAddress(dbUser.getHomeAddress()));
        }
        return user;
    }
}
