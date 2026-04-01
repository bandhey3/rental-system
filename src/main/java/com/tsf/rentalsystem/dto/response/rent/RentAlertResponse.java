package com.tsf.rentalsystem.dto.response.rent;

import lombok.Builder; import lombok.Data;
import java.math.BigDecimal;

@Data @Builder
public class RentAlertResponse {
    private Long id;
    private String city;
    private String area;
    private BigDecimal minRent;
    private BigDecimal maxRent;
    private Integer minBedrooms;
    private Integer maxBedrooms;
    private String propertyType;
    private boolean active;
}
