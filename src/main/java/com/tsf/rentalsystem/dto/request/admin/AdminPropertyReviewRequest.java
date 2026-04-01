package com.tsf.rentalsystem.dto.request.admin;

import com.tsf.rentalsystem.entity.enums.ListingStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AdminPropertyReviewRequest {
    @NotNull private ListingStatus status;
    private String remarks;
}
