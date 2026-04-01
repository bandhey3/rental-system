package com.tsf.rentalsystem.dto.response.rent;

import lombok.Builder; import lombok.Data;
import java.time.LocalDateTime;

@Data @Builder
public class RentAgreementResponse {
    private Long id;
    private Long rentId;
    private String content;
    private String documentUrl;
    private String status;
    private LocalDateTime landlordSignedAt;
    private LocalDateTime tenantSignedAt;
    private LocalDateTime expiresAt;
    private String version;
}
