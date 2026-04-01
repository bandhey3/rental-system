package com.tsf.rentalsystem.dto.response.property;

import lombok.Builder; import lombok.Data;

@Data @Builder
public class PropertyDetailResponse {
    private PropertyResponse property;
    private double averageRating;
    private int reviewCount;
    private boolean savedByCurrentUser;
}
