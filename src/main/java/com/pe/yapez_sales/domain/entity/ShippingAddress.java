package com.pe.yapez_sales.domain.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShippingAddress implements Serializable {
    private String street;
    private String number;
    private String city;
    private String state;
    private String postalCode;
    private String country;
}