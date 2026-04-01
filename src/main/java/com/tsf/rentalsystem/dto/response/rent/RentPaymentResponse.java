package com.tsf.rentalsystem.dto.response.rent;

import com.tsf.rentalsystem.entity.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RentPaymentResponse {

    private Long id;
    private Long rentId;

    private BigDecimal amount;
    private BigDecimal lateFee;
    private BigDecimal totalAmount; // amount + lateFee

    private PaymentStatus status;

    private LocalDate dueDate;
    private LocalDate paidDate;
    private String paymentMonth;      // e.g. "2024-03"

    private String razorpayOrderId;
    private String razorpayPaymentId;
    private String receiptUrl;
    private String notes;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}