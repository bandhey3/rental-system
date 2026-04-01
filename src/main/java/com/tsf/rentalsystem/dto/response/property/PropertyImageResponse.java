package com.tsf.rentalsystem.dto.response.property;

import lombok.Builder; import lombok.Data;

@Data @Builder
public class PropertyImageResponse {
    private Long id;
    private String imageUrl;
    private boolean primary;
    private int displayOrder;
}
