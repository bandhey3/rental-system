package com.tsf.rentalsystem.dto.request.property;

import com.tsf.rentalsystem.entity.enums.PropertyType;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class PropertySearchRequest {
    private String city;
    private String keyword;
    private PropertyType propertyType;
    private BigDecimal minRent;
    private BigDecimal maxRent;
    private Integer bedrooms;
    private boolean furnished;
    private int page = 0;
    private int size = 20;
    private String sortBy = "createdAt";
    private String sortDir = "desc";
}
