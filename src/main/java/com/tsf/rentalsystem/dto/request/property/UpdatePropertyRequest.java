package com.tsf.rentalsystem.dto.request.property;

import com.tsf.rentalsystem.entity.enums.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class UpdatePropertyRequest {
    private String title;
    private String description;
    private BigDecimal rentAmount;
    private BigDecimal depositAmount;
    private String address;
    private String city;
    private String state;
    private String pincode;
    private Integer bedrooms;
    private Integer bathrooms;
    private Double areaInSqFt;
    private boolean furnished;
    private boolean parkingAvailable;
    private boolean petsAllowed;
    private TenantType preferredTenantType;
}
