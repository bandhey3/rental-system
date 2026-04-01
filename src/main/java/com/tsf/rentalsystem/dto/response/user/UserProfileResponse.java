package com.tsf.rentalsystem.dto.response.user;

import com.tsf.rentalsystem.entity.enums.Role;
import com.tsf.rentalsystem.entity.enums.VerificationStatus;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data @Builder
public class UserProfileResponse {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String phone;
    private String bio;
    private String address;
    private String avatarUrl;
    private Role role;
    private VerificationStatus verificationStatus;
    private boolean emailVerified;
    private boolean phoneVerified;
    private LocalDateTime lastLoginAt;
    private LocalDateTime createdAt;
}
