package com.tsf.rentalsystem.dto.response.review;

import lombok.Builder; import lombok.Data;

@Data @Builder
public class ReviewSummaryResponse {
    private Long id;
    private int rating;
    private String comment;
    private String reviewerName;
}
