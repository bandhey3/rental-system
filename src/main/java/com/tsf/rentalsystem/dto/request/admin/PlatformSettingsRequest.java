package com.tsf.rentalsystem.dto.request.admin;

import lombok.Data;

@Data
public class PlatformSettingsRequest {
    private boolean maintenanceMode;
    private String maintenanceMessage;
    private int maxFreeListings;
    private String supportEmail;
}
