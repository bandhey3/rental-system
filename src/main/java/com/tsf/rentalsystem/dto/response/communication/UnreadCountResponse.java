package com.tsf.rentalsystem.dto.response.communication;

import lombok.Builder; import lombok.Data;

@Data @Builder
public class UnreadCountResponse {
    private long messages;
    private long notifications;
    private long total;
}
