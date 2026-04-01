package com.tsf.rentalsystem.dto.response.user;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data @Builder
public class UserListResponse {
    private List<UserProfileResponse> users;
    private long totalElements;
    private int totalPages;
    private int currentPage;
}
