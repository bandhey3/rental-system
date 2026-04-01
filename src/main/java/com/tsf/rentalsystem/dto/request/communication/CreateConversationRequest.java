package com.tsf.rentalsystem.dto.request.communication;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateConversationRequest {
    @NotNull private Long recipientId;
    @NotNull private Long propertyId;
    private String initialMessage;
}
