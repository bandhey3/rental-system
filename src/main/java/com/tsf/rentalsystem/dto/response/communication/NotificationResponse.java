package com.tsf.rentalsystem.dto.response.communication;

import com.tsf.rentalsystem.entity.enums.NotificationChannel;
import com.tsf.rentalsystem.entity.enums.NotificationEvent;
import lombok.Builder; import lombok.Data;
import java.time.LocalDateTime;

@Data @Builder
public class NotificationResponse {
    private Long id;
    private NotificationEvent event;
    private NotificationChannel channel;
    private String title;
    private String body;
    private boolean read;
    private String referenceId;
    private String referenceType;
    private LocalDateTime createdAt;
}
