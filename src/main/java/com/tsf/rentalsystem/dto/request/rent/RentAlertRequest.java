package com.tsf.rentalsystem.dto.request.rent;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class RentAlertRequest {
    private String city;
    private String area;
    private BigDecimal minRent;
    private BigDecimal maxRent;
    private Integer minBedrooms;
    private Integer maxBedrooms;
    private String propertyType;
    private String keywords;
}
