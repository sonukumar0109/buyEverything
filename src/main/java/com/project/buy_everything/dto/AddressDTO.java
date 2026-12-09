package com.project.buy_everything.dto;

import lombok.Data;

@Data
public class AddressDTO {
    private String city;
    private String state;
    private String country;
    private String zipCode;
}
