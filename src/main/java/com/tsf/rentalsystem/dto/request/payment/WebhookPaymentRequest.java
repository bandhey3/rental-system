package com.tsf.rentalsystem.dto.request.payment;

import lombok.Data;

@Data
public class WebhookPaymentRequest {
    private String event;
    private String accountId;
    private Object payload;
}
