package com.tsf.rentalsystem.dto.response.review;

import lombok.Builder; import lombok.Data;
import java.util.List;

@Data @Builder
public class ReviewListResponse {
    private List<ReviewResponse> reviews;
    private long totalElements;
    private int totalPages;
    private double averageRating;
}
