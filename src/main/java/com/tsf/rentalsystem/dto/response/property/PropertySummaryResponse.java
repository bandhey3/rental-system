package com.tsf.rentalsystem.dto.response.property;

import com.tsf.rentalsystem.entity.enums.ListingStatus;
import com.tsf.rentalsystem.entity.enums.PropertyType;
import lombok.Builder; import lombok.Data;
import java.math.BigDecimal;

@Data @Builder
public class PropertySummaryResponse {
    private Long id;
    private String title;
    private String city;
    private String state;
    private BigDecimal rentAmount;
    private PropertyType propertyType;
    private ListingStatus status;
    private Integer bedrooms;
    private boolean furnished;
    private String thumbnailUrl;
    private double averageRating;
}
