package com.tsf.rentalsystem.dto.response.marketing;

import com.tsf.rentalsystem.entity.enums.SubscriptionPlan;
import lombok.Builder; import lombok.Data;
import java.math.BigDecimal;

@Data @Builder
public class PlanConfigResponse {
    private SubscriptionPlan plan;
    private String displayName;
    private BigDecimal monthlyPrice;
    private BigDecimal yearlyPrice;
    private int maxListings;
    private int maxFeaturedListings;
    private boolean analyticsEnabled;
    private boolean prioritySupport;
    private String features;
}
