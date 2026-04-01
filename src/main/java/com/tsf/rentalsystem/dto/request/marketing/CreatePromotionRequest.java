package com.tsf.rentalsystem.dto.request.marketing;

import com.tsf.rentalsystem.entity.enums.PromotionType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CreatePromotionRequest {
    @NotNull private Long propertyId;
    @NotNull private PromotionType promotionType;
    @NotNull private LocalDateTime startDate;
    @NotNull private LocalDateTime endDate;
    private String paymentReference;
}
