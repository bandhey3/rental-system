package com.tsf.rentalsystem.dto.request.property;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PropertyInquiryRequest {
    @NotNull private Long propertyId;
    @NotBlank private String message;
}
