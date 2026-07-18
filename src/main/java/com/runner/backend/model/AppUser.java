package com.runner.backend.model;

import com.runner.backend.enums.TransportMode;
import com.runner.backend.enums.UserRole;
import com.runner.backend.enums.VerificationStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AppUser {
    private String id;
    private String firebaseUid;
    private String email;
    private String phone;
    private String fullName;
    private String avatarUrl;
    private UserRole role;
    private VerificationStatus verificationStatus;
    private TransportMode transportMode;
    private String bio;
    private Double ratingAvg;
    private Integer completedErrandsCount;
    private boolean available;
    private Address homeAddress;
}
