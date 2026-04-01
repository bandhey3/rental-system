package com.tsf.rentalsystem.dto.request.property;

import com.tsf.rentalsystem.entity.enums.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class CreatePropertyRequest {
    @NotBlank private String title;
    private String description;
    @NotNull private PropertyType propertyType;
    @NotNull private PropertyCategory category;
    @NotNull private RentalDurationType rentalDurationType;
    @NotNull private BigDecimal rentAmount;
    private BigDecimal depositAmount;
    @NotBlank private String address;
    @NotBlank private String city;
    @NotBlank private String state;
    @NotBlank private String pincode;
    private Double latitude;
    private Double longitude;
    private Integer bedrooms;
    private Integer bathrooms;
    private Double areaInSqFt;
    private Integer floor;
    private Integer totalFloors;
    private boolean furnished;
    private boolean parkingAvailable;
    private boolean petsAllowed;
    private TenantType preferredTenantType;
}
