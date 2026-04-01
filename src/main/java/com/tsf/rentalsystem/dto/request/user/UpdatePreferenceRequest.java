package com.tsf.rentalsystem.dto.request.user;

import lombok.Data;

@Data
public class UpdatePreferenceRequest {
    private String preferredLanguage;
    private String currency;
    private String timezone;
}
