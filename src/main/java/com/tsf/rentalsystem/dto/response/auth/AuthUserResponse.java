package com.tsf.rentalsystem.dto.response.auth;

import com.tsf.rentalsystem.entity.enums.Role;
import com.tsf.rentalsystem.entity.enums.VerificationStatus;
import lombok.Builder;
import lombok.Data;

@Data @Builder
public class AuthUserResponse {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private Role role;
    private VerificationStatus verificationStatus;
    private boolean emailVerified;
    private String avatarUrl;
}
