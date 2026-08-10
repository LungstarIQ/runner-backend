package com.runner.backend.model;

import lombok.Data;

import java.util.UUID;

@Data
public class LocationModel {
    private UUID id;
    private Double latitude;
    private Double longitude;
    private String addressLine;
    private String suburb;
    private String city;
}