package com.tsf.rentalsystem.dto.response.admin;

import lombok.Builder; import lombok.Data;

@Data @Builder
public class AdminActionResponse {
    private boolean success;
    private String action;
    private String message;
}
