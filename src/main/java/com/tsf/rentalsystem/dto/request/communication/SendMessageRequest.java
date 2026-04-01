package com.tsf.rentalsystem.dto.request.communication;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SendMessageRequest {
    @NotNull private Long conversationId;
    @NotBlank private String content;
    private String attachmentUrl;
    private String attachmentType;
}
