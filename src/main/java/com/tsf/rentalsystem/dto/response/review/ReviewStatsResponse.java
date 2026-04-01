package com.tsf.rentalsystem.dto.response.review;

import lombok.Builder; import lombok.Data;
import java.util.Map;

@Data @Builder
public class ReviewStatsResponse {
    private Long propertyId;
    private double averageRating;
    private long totalReviews;
    private Map<Integer, Long> ratingDistribution;
}
