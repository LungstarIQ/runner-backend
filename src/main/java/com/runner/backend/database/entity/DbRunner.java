package com.runner.backend.database.entity;

import com.runner.backend.enums.TransportMode;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "runners")
public class DbRunner extends DbBaseEntity {

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    private TransportMode transportMode;

    private Double rating = 5.0;

    @OneToOne(mappedBy = "runner", cascade = CascadeType.ALL, orphanRemoval = true)
    private DbBankAccount bankAccount;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "location_id")
    private DbLocation location;
}
