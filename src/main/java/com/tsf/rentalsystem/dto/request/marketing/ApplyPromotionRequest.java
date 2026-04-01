package com.tsf.rentalsystem.dto.request.marketing;

import com.tsf.rentalsystem.entity.enums.PromotionType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ApplyPromotionRequest {
    @NotNull private Long propertyId;
    @NotNull private PromotionType promotionType;
}
