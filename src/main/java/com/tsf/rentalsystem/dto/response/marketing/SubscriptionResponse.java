package com.tsf.rentalsystem.dto.response.marketing;

import com.tsf.rentalsystem.entity.enums.SubscriptionPlan;
import com.tsf.rentalsystem.entity.enums.SubscriptionStatus;
import lombok.Builder; import lombok.Data;
import java.time.LocalDateTime;

@Data @Builder
public class SubscriptionResponse {
    private Long id;
    private SubscriptionPlan plan;
    private SubscriptionStatus status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private boolean autoRenew;
}
