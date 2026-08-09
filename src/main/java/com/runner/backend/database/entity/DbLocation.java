package com.runner.backend.database.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "locations")
public class DbLocation extends DbBaseEntity {

    private Double latitude;
    private Double longitude;
    private String addressLine;
    private String suburb;
    private String city;
}