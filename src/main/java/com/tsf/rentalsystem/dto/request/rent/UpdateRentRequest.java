package com.tsf.rentalsystem.dto.request.rent;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class UpdateRentRequest {
    private BigDecimal rentAmount;
    private BigDecimal maintenanceCharges;
    private int paymentDueDay;
    private boolean autoRenewal;
}
