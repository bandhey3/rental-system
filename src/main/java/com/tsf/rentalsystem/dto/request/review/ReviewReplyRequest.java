package com.tsf.rentalsystem.dto.request.review;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ReviewReplyRequest {
    @NotBlank private String reply;
}
