package com.tsf.rentalsystem.dto.request.admin;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AdminBanRequest {
    @NotBlank private String reason;
    private boolean permanent;
    private int durationDays;
}
