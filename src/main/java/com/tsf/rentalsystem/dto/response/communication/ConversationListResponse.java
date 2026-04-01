package com.tsf.rentalsystem.dto.response.communication;

import lombok.Builder; import lombok.Data;
import java.util.List;

@Data @Builder
public class ConversationListResponse {
    private List<ConversationResponse> conversations;
    private long totalUnread;
}
