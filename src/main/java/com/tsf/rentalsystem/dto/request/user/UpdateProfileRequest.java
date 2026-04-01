package com.tsf.rentalsystem.dto.request.user;

import lombok.Data;

@Data
public class UpdateProfileRequest {
    private String firstName;
    private String lastName;
    private String phone;
    private String bio;
    private String address;
}
