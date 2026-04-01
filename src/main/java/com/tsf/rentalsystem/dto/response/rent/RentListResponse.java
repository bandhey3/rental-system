package com.tsf.rentalsystem.dto.response.rent;

import lombok.Builder; import lombok.Data;
import java.util.List;

@Data @Builder
public class RentListResponse {
    private List<RentSummaryResponse> rents;
    private long totalElements;
    private int totalPages;
}
