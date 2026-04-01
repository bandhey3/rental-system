package com.tsf.rentalsystem.dto.request.marketing;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UpdatePromotionRequest {
    private LocalDateTime endDate;
    private boolean active;
}
