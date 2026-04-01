package com.tsf.rentalsystem.dto.response.marketing;

import com.tsf.rentalsystem.entity.enums.PromotionType;
import lombok.Builder; import lombok.Data;
import java.time.LocalDateTime;

@Data @Builder
public class PromotionResponse {
    private Long id;
    private Long propertyId;
    private String propertyTitle;
    private PromotionType promotionType;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private boolean active;
}
