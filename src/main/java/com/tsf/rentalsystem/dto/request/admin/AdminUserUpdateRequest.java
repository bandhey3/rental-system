package com.tsf.rentalsystem.dto.request.admin;

import com.tsf.rentalsystem.entity.enums.Role;
import lombok.Data;

@Data
public class AdminUserUpdateRequest {
    private Role role;
    private Boolean active;
    private Boolean emailVerified;
}
