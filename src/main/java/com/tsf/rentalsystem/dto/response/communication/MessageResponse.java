package com.tsf.rentalsystem.dto.response.communication;

import com.tsf.rentalsystem.entity.enums.MessageStatus;
import lombok.Builder; import lombok.Data;
import java.time.LocalDateTime;

@Data @Builder
public class MessageResponse {
    private Long id;
    private Long conversationId;
    private Long senderId;
    private String senderName;
    private String senderAvatar;
    private String content;
    private MessageStatus status;
    private String attachmentUrl;
    private String attachmentType;
    private LocalDateTime createdAt;
}
