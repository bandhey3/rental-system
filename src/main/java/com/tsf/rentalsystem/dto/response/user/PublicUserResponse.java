package com.tsf.rentalsystem.dto.response.user;

import com.tsf.rentalsystem.entity.enums.Role;
import lombok.Builder;
import lombok.Data;

@Data @Builder
public class PublicUserResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String avatarUrl;
    private Role role;
    private boolean verified;
}
