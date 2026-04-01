package com.tsf.rentalsystem.dto.request.property;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CreateViewingScheduleRequest {
    @NotNull private Long propertyId;
    @NotNull private LocalDateTime scheduledAt;
    private String notes;
}
