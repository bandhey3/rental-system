package com.tsf.rentalsystem.dto.response.admin;

import lombok.Builder; import lombok.Data;
import java.util.Map;

@Data @Builder
public class PlatformStatsResponse {
    private Map<String, Long> usersByRole;
    private Map<String, Long> propertiesByStatus;
    private Map<String, Long> rentsByStatus;
    private Map<String, Long> paymentsByStatus;
}
