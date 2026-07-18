package com.runner.backend.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Address {
    private Long addressId;
    private String line1;
    private String suburb;
    private String city;
    private String province;
    private String postalCode;
    private Double lat;
    private Double lng;
}
