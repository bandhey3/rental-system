package com.tsf.rentalsystem.dto.response.payment;

import lombok.Builder; import lombok.Data;
import java.math.BigDecimal;

@Data @Builder
public class RefundResponse {
    private String refundId;
    private BigDecimal refundAmount;
    private String status;
    private String message;
}
