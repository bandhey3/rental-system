package com.tsf.rentalsystem.dto.request.communication;

import com.tsf.rentalsystem.entity.enums.NotificationChannel;
import lombok.Data;
import java.util.List;

@Data
public class UpdateNotificationPreferenceRequest {
    private List<NotificationChannel> enabledChannels;
}
