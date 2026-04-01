package com.tsf.rentalsystem.dto.request.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OtpVerifyRequest {
    @NotBlank private String identifier;
    @NotBlank private String otp;
    @NotBlank private String purpose;
}
