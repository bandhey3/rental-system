package com.tsf.rentalsystem.dto.response.payment;

import com.tsf.rentalsystem.entity.enums.PaymentStatus;
import lombok.Builder; import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data @Builder
public class PaymentResponse {
    private Long id;
    private BigDecimal amount;
    private String currency;
    private PaymentStatus status;
    private String razorpayOrderId;
    private String razorpayPaymentId;
    private String purpose;
    private String referenceId;
    private String receiptNumber;
    private LocalDateTime createdAt;
}
