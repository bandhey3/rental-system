package com.tsf.rentalsystem.dto.request.review;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UpdateReviewRequest {
    @Min(1) @Max(5) private int rating;
    private String comment;
}
