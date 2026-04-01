package com.tsf.rentalsystem.dto.response.auth;

import lombok.Builder;
import lombok.Data;

@Data @Builder
public class LoginResponse {
    private TokenResponse tokens;
    private AuthUserResponse user;
}
