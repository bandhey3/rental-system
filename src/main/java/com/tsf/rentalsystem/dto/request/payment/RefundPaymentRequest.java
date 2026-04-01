package com.tsf.rentalsystem.dto.request.payment;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class RefundPaymentRequest {
    @NotNull private Long paymentId;
    private BigDecimal refundAmount;
    private String reason;
}
