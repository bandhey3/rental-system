package com.tsf.rentalsystem.dto.response.marketing;

import lombok.Builder; import lombok.Data;

@Data @Builder
public class SubscriptionDetailResponse {
    private SubscriptionResponse subscription;
    private PlanConfigResponse planConfig;
}
