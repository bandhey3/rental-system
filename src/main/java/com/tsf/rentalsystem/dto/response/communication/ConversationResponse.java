package com.tsf.rentalsystem.dto.response.communication;

import com.tsf.rentalsystem.dto.response.user.UserSummaryResponse;
import lombok.Builder; import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data @Builder
public class ConversationResponse {
    private Long id;
    private UserSummaryResponse participantOne;
    private UserSummaryResponse participantTwo;
    private Long propertyId;
    private String propertyTitle;
    private String lastMessagePreview;
    private LocalDateTime lastMessageAt;
    private List<MessageResponse> messages;
    private long unreadCount;
}
