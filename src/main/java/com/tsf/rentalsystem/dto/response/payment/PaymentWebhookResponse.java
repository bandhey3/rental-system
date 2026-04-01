package com.tsf.rentalsystem.dto.response.payment;

import lombok.Builder; import lombok.Data;

@Data @Builder
public class PaymentWebhookResponse {
    private boolean processed;
    private String message;
}
