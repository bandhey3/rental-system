package com.tsf.rentalsystem.dto.response.rent;

import com.tsf.rentalsystem.dto.response.property.PropertySummaryResponse;
import com.tsf.rentalsystem.dto.response.user.UserSummaryResponse;
import com.tsf.rentalsystem.entity.enums.RentStatus;
import com.tsf.rentalsystem.entity.enums.RentalDurationType;
import lombok.Builder; import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data @Builder
public class RentResponse {
    private Long id;
    private PropertySummaryResponse property;
    private UserSummaryResponse tenant;
    private UserSummaryResponse landlord;
    private BigDecimal rentAmount;
    private BigDecimal depositAmount;
    private BigDecimal maintenanceCharges;
    private RentStatus status;
    private RentalDurationType durationType;
    private LocalDate startDate;
    private LocalDate endDate;
    private int paymentDueDay;
    private boolean autoRenewal;
    private LocalDateTime createdAt;
}
