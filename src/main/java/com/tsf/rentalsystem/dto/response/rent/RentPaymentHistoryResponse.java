package com.tsf.rentalsystem.dto.response.rent;

import com.tsf.rentalsystem.entity.enums.PaymentStatus;
import lombok.Builder; import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data @Builder
public class RentPaymentHistoryResponse {
    private List<PaymentEntry> payments;
    private long totalElements;
    private int totalPages;

    @Data @Builder
    public static class PaymentEntry {
        private Long id;
        private BigDecimal amount;
        private PaymentStatus status;
        private LocalDate dueDate;
        private LocalDate paidDate;
        private String paymentMonth;
        private String receiptUrl;
    }
}
