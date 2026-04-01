package com.tsf.rentalsystem.dto.request.rent;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class RentPaymentRequest {
    @NotNull private Long rentId;
    @NotNull private BigDecimal amount;
    @NotNull private String paymentMonth;
    private LocalDate dueDate;
    private String razorpayOrderId;
    private String razorpayPaymentId;
    private String notes;
}
