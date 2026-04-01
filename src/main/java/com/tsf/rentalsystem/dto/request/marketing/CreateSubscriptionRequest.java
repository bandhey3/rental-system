package com.tsf.rentalsystem.dto.request.marketing;

import com.tsf.rentalsystem.entity.enums.SubscriptionPlan;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateSubscriptionRequest {
    @NotNull private SubscriptionPlan plan;
    private boolean autoRenew;
    private String paymentReference;
}
