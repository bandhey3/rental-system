package com.tsf.rentalsystem.dto.request.property;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddAmenityRequest {
    @NotBlank private String name;
    private String category;
    private String icon;
}
