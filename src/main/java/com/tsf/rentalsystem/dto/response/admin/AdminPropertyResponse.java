package com.tsf.rentalsystem.dto.response.admin;

import com.tsf.rentalsystem.entity.enums.ListingStatus;
import com.tsf.rentalsystem.entity.enums.PropertyType;
import lombok.Builder; import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data @Builder
public class AdminPropertyResponse {
    private Long id;
    private String title;
    private String city;
    private BigDecimal rentAmount;
    private PropertyType propertyType;
    private ListingStatus status;
    private String landlordName;
    private String landlordEmail;
    private LocalDateTime createdAt;
}
