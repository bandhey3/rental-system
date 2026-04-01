package com.tsf.rentalsystem.dto.response.property;

import com.tsf.rentalsystem.dto.response.user.UserSummaryResponse;
import com.tsf.rentalsystem.entity.enums.*;
import lombok.Builder; import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data @Builder
public class PropertyResponse {
    private Long id;
    private String title;
    private String description;
    private PropertyType propertyType;
    private PropertyCategory category;
    private ListingStatus status;
    private RentalDurationType rentalDurationType;
    private BigDecimal rentAmount;
    private BigDecimal depositAmount;
    private String address;
    private String city;
    private String state;
    private String pincode;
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
    private List<PropertyImageResponse> images;
    private List<PropertyAmenityResponse> amenities;
    private UserSummaryResponse landlord;
    private LocalDateTime createdAt;
}
