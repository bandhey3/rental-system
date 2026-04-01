package com.tsf.rentalsystem.dto.response.user;

import lombok.Builder;
import lombok.Data;

@Data @Builder
public class UserPreferenceResponse {
    private boolean emailNotifications;
    private boolean smsNotifications;
    private boolean pushNotifications;
    private boolean whatsappNotifications;
    private String preferredLanguage;
    private String currency;
    private String timezone;
}
