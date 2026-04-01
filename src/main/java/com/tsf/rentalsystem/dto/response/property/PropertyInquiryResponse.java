package com.tsf.rentalsystem.dto.response.property;

import com.tsf.rentalsystem.dto.response.user.UserSummaryResponse;
import lombok.Builder; import lombok.Data;
import java.time.LocalDateTime;

@Data @Builder
public class PropertyInquiryResponse {
    private Long id;
    private Long propertyId;
    private String propertyTitle;
    private UserSummaryResponse tenant;
    private String message;
    private String status;
    private LocalDateTime createdAt;
}
