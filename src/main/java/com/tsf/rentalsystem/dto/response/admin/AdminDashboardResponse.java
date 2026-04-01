package com.tsf.rentalsystem.dto.response.admin;

import lombok.Builder; import lombok.Data;
import java.math.BigDecimal;

@Data @Builder
public class AdminDashboardResponse {
    private long totalUsers;
    private long totalLandlords;
    private long totalTenants;
    private long totalProperties;
    private long activeRents;
    private long pendingApprovals;
    private BigDecimal totalRevenueThisMonth;
    private long newUsersToday;
    private long newPropertiesThisWeek;
}
