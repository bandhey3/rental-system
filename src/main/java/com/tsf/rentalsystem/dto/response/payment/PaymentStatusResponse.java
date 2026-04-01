package com.tsf.rentalsystem.dto.response.payment;

import com.tsf.rentalsystem.entity.enums.PaymentStatus;
import lombok.Builder; import lombok.Data;

@Data @Builder
public class PaymentStatusResponse {
    private String orderId;
    private PaymentStatus status;
    private String message;
}
