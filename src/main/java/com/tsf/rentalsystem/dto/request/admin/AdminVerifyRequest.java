package com.tsf.rentalsystem.dto.request.admin;

import com.tsf.rentalsystem.entity.enums.VerificationStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AdminVerifyRequest {
    @NotNull private VerificationStatus status;
    private String remarks;
}
