package com.tsf.rentalsystem.dto.response.payment;

import lombok.Builder; import lombok.Data;
import java.math.BigDecimal;

@Data @Builder
public class PaymentDetailResponse {
    private PaymentResponse payment;
    private BigDecimal refundedAmount;
    private String refundId;
    private String failureReason;
}
