package com.tsf.rentalsystem.dto.request.user;

import lombok.Data;

@Data
public class UpdateNotificationSettingsRequest {
    private Boolean emailNotifications;
    private Boolean smsNotifications;
    private Boolean pushNotifications;
    private Boolean whatsappNotifications;
}
