package com.tsf.rentalsystem.dto.request.property;

import com.tsf.rentalsystem.entity.enums.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class PropertyFilterRequest {
    private String city;
    private String state;
    private PropertyType propertyType;
    private PropertyCategory category;
    private BigDecimal minRent;
    private BigDecimal maxRent;
    private Integer minBedrooms;
    private Integer maxBedrooms;
    private Boolean furnished;
    private Boolean parkingAvailable;
    private Boolean petsAllowed;
    private TenantType tenantType;
    private ListingStatus status;
    private int page = 0;
    private int size = 20;
}
