package com.tsf.rentalsystem.dto.request.property;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UpdateViewingScheduleRequest {
    private LocalDateTime scheduledAt;
    private String status;
    private String notes;
}
