package com.tsf.rentalsystem.dto.request.rent;

import com.tsf.rentalsystem.entity.enums.RentalDurationType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CreateRentRequest {
    @NotNull private Long propertyId;
    @NotNull private Long tenantId;
    @NotNull private BigDecimal rentAmount;
    private BigDecimal depositAmount;
    private BigDecimal maintenanceCharges;
    @NotNull private RentalDurationType durationType;
    @NotNull private LocalDate startDate;
    private LocalDate endDate;
    private int paymentDueDay = 1;
    private boolean autoRenewal;
}
