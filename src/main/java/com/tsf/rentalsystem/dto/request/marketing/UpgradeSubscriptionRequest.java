package com.tsf.rentalsystem.dto.request.marketing;

import com.tsf.rentalsystem.entity.enums.SubscriptionPlan;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpgradeSubscriptionRequest {
    @NotNull private SubscriptionPlan newPlan;
    private String paymentReference;
}
