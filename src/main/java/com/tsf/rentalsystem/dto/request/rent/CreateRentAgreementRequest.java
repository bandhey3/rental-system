package com.tsf.rentalsystem.dto.request.rent;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CreateRentAgreementRequest {
    @NotNull private Long rentId;
    private String content;
    private LocalDateTime expiresAt;
    private String version;
}
