package com.tsf.rentalsystem.dto.response.admin;

import com.tsf.rentalsystem.entity.enums.Role;
import com.tsf.rentalsystem.entity.enums.VerificationStatus;
import lombok.Builder; import lombok.Data;
import java.time.LocalDateTime;

@Data @Builder
public class AdminUserResponse {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String phone;
    private Role role;
    private VerificationStatus verificationStatus;
    private boolean active;
    private boolean banned;
    private boolean emailVerified;
    private LocalDateTime lastLoginAt;
    private LocalDateTime createdAt;
}
