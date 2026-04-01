package com.tsf.rentalsystem.dto.response.property;

import lombok.Builder; import lombok.Data;

@Data @Builder
public class PropertyAmenityResponse {
    private Long id;
    private String name;
    private String category;
    private String icon;
}
