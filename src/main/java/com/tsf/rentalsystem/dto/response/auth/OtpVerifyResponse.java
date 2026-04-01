package com.tsf.rentalsystem.dto.response.auth;

import lombok.Builder;
import lombok.Data;

@Data @Builder
public class OtpVerifyResponse {
    private boolean verified;
    private String message;
}
