package com.tsf.rentalsystem.dto.response.property;

import lombok.Builder; import lombok.Data;
import java.time.LocalDateTime;

@Data @Builder
public class SavedPropertyResponse {
    private Long id;
    private PropertySummaryResponse property;
    private LocalDateTime savedAt;
}
