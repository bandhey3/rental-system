package com.tsf.rentalsystem.dto.request.communication;

import com.tsf.rentalsystem.entity.enums.NotificationChannel;
import com.tsf.rentalsystem.entity.enums.NotificationEvent;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SendNotificationRequest {
    @NotNull private Long userId;
    @NotNull private NotificationEvent event;
    private NotificationChannel channel;
    private String title;
    private String body;
    private String referenceId;
    private String referenceType;
}
