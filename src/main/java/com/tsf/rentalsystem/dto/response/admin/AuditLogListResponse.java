package com.tsf.rentalsystem.dto.response.admin;

import lombok.Builder; import lombok.Data;
import java.util.List;

@Data @Builder
public class AuditLogListResponse {
    private List<AuditLogResponse> logs;
    private long totalElements;
    private int totalPages;
}
