package com.tsf.rentalsystem.dto.response.marketing;

import lombok.Builder; import lombok.Data;
import java.util.List;

@Data @Builder
public class PromotionListResponse {
    private List<PromotionResponse> promotions;
    private long totalElements;
}
