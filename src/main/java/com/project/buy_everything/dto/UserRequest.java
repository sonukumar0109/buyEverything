package com.project.buy_everything.dto;

import com.project.buy_everything.model.Address;
import com.project.buy_everything.model.UserRole;
import lombok.Data;

@Data
public class UserRequest {
    private String name;
    private String email;
    private String number;
    private AddressDTO address;
}
