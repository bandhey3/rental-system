package com.tsf.rentalsystem.dto.response.payment;

import lombok.Builder; import lombok.Data;
import java.util.List;

@Data @Builder
public class PaymentListResponse {
    private List<PaymentResponse> payments;
    private long totalElements;
    private int totalPages;
}
