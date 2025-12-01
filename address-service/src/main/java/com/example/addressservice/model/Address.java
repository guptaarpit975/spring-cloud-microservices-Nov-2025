package com.example.addressservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Address {
    long addressId;
    String addLine1;
    String addLine2;
    String city;
    String state;
    String country;
    String pincode;
}
