package com.tsf.rentalsystem.dto.request.rent;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class RenewRentRequest {
    @NotNull private LocalDate newEndDate;
    private BigDecimal newRentAmount;
}
