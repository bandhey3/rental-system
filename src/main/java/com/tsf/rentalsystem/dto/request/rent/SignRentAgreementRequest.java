package com.tsf.rentalsystem.dto.request.rent;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SignRentAgreementRequest {
    @NotNull private Long agreementId;
    private String signatureUrl;
}
