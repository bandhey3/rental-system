package com.tsf.rentalsystem.dto.response.rent;

import lombok.Builder; import lombok.Data;

@Data @Builder
public class RentDetailResponse {
    private RentResponse rent;
    private RentAgreementSummaryResponse agreement;
    private RentPaymentHistoryResponse recentPayments;
}
