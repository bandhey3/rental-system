package com.tsf.rentalsystem.dto.response.user;

import com.tsf.rentalsystem.entity.enums.Role;
import lombok.Builder;
import lombok.Data;

@Data @Builder
public class UserSummaryResponse {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String avatarUrl;
    private Role role;
}
