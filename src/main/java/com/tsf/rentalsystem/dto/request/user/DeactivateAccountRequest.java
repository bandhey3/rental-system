package com.tsf.rentalsystem.dto.request.user;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DeactivateAccountRequest {
    @NotBlank private String password;
    private String reason;
}
