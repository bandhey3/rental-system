package com.tsf.rentalsystem.dto.response.communication;

import lombok.Builder; import lombok.Data;
import java.util.List;

@Data @Builder
public class NotificationListResponse {
    private List<NotificationResponse> notifications;
    private long totalElements;
    private int totalPages;
    private long unreadCount;
}
