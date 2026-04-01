package com.tsf.rentalsystem.dto.response.property;

import com.tsf.rentalsystem.dto.response.user.UserSummaryResponse;
import lombok.Builder; import lombok.Data;
import java.time.LocalDateTime;

@Data @Builder
public class ViewingScheduleResponse {
    private Long id;
    private Long propertyId;
    private String propertyTitle;
    private UserSummaryResponse tenant;
    private UserSummaryResponse landlord;
    private LocalDateTime scheduledAt;
    private String status;
    private String notes;
    private String meetingLink;
}
