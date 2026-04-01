package com.tsf.rentalsystem.dto.response.review;

import com.tsf.rentalsystem.dto.response.user.PublicUserResponse;
import lombok.Builder; import lombok.Data;
import java.time.LocalDateTime;

@Data @Builder
public class ReviewResponse {
    private Long id;
    private Long propertyId;
    private PublicUserResponse reviewer;
    private int rating;
    private String comment;
    private String reply;
    private boolean verified;
    private LocalDateTime createdAt;
}
