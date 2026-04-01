package com.tsf.rentalsystem.dto.response.rent;

import lombok.Builder; import lombok.Data;

@Data @Builder
public class RentAgreementSummaryResponse {
    private Long id;
    private String status;
    private String documentUrl;
    private boolean fullyExecuted;
}
