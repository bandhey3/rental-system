package com.tsf.rentalsystem.dto.request.payment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class InitiatePaymentRequest {
    @NotNull private BigDecimal amount;
    @NotBlank private String currency;
    @NotBlank private String purpose;
    private String referenceId;
    private String referenceType;
}
