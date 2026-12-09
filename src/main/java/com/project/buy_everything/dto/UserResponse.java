package com.project.buy_everything.dto;

import com.project.buy_everything.model.Address;
import com.project.buy_everything.model.UserRole;
import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String number;
    private UserRole role ;
    private AddressDTO address;
}
