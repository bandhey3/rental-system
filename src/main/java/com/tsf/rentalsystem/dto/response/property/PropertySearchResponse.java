package com.tsf.rentalsystem.dto.response.property;

import lombok.Builder; import lombok.Data;
import java.util.List;

@Data @Builder
public class PropertySearchResponse {
    private List<PropertySummaryResponse> results;
    private long totalCount;
    private String query;
}
