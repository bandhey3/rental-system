package com.tsf.rentalsystem.dto.response.property;

import lombok.Builder; import lombok.Data;
import java.util.List;

@Data @Builder
public class PropertyListResponse {
    private List<PropertySummaryResponse> properties;
    private long totalElements;
    private int totalPages;
    private int currentPage;
    private int pageSize;
}
