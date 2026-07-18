package com.runner.backend.database.entity;

import com.runner.backend.enums.TransportMode;
import com.runner.backend.enums.UserRole;
import com.runner.backend.enums.VerificationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// One table for both posters and runners (role = BOTH covers people doing
// both). Not splitting into a separate RunnerProfile table -- the
// runner-only fields (transportMode, ratingAvg, completedErrandsCount)
// are just nullable for pure posters. Revisit only if that set of fields
// grows a lot.
@Entity
@Getter
@Setter
@Table(name = "db_user")
public class DbUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String firebaseUid;

    private String email;
    private String phone;
    private String fullName;
    private String avatarUrl;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    @Enumerated(EnumType.STRING)
    private VerificationStatus verificationStatus = VerificationStatus.UNVERIFIED;

    @Enumerated(EnumType.STRING)
    private TransportMode transportMode;

    private String bio;
    private Double ratingAvg;
    private Integer completedErrandsCount = 0;
    private boolean available = true;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "home_address_id")
    private DbAddress homeAddress;
}
