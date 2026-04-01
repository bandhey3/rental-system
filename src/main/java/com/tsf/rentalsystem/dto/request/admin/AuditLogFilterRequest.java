package com.tsf.rentalsystem.dto.request.admin;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AuditLogFilterRequest {
    private Long actorId;
    private String action;
    private String entityType;
    private LocalDateTime from;
    private LocalDateTime to;
    private int page = 0;
    private int size = 50;
}
