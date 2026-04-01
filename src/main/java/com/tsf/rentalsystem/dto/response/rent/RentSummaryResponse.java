package com.tsf.rentalsystem.dto.response.rent;

import com.tsf.rentalsystem.entity.enums.RentStatus;
import lombok.Builder; import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data @Builder
public class RentSummaryResponse {
    private Long id;
    private String propertyTitle;
    private String propertyCity;
    private BigDecimal rentAmount;
    private RentStatus status;
    private LocalDate startDate;
    private LocalDate endDate;
}
