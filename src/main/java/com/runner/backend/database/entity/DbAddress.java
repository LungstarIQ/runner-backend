package com.runner.backend.database.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// Its own entity -- reused for a user's home address, an errand's pickup,
// and its dropoff. Splitting it out mirrors DbAddress in your reference
// project. Not splitting further than this: pickup/dropoff don't need to
// be different entity types, they're both just "a place".
@Entity
@Getter
@Setter
@Table(name = "db_address")
public class DbAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;

    private String line1;
    private String suburb;
    private String city;
    private String province;
    private String postalCode;
    private Double lat;
    private Double lng;
}
