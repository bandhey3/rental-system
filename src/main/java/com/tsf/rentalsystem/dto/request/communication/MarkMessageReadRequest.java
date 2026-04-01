package com.tsf.rentalsystem.dto.request.communication;

import lombok.Data;
import java.util.List;

@Data
public class MarkMessageReadRequest {
    private List<Long> messageIds;
    private Long conversationId;
}
