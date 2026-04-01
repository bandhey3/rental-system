package com.tsf.rentalsystem.controller.admin;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.request.admin.*;
import com.tsf.rentalsystem.dto.response.admin.*;
import com.tsf.rentalsystem.dto.response.user.UserListResponse;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.admin.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController extends BaseController {

    private final AdminService adminService;

    public AdminController(UserRepository userRepository, AdminService adminService) {
        super(userRepository);
        this.adminService = adminService;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<AdminDashboardResponse> getDashboard() {
        return ResponseEntity.ok(adminService.getDashboard());
    }

    @GetMapping("/stats")
    public ResponseEntity<PlatformStatsResponse> getStats() {
        return ResponseEntity.ok(adminService.getPlatformStats());
    }

    @GetMapping("/users")
    public ResponseEntity<UserListResponse> getUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(adminService.getUsers(page, size, role, keyword));
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<AdminUserResponse> getUserById(@PathVariable Long userId) {
        return ResponseEntity.ok(adminService.getUserById(userId));
    }

    @PostMapping("/users/{userId}/ban")
    public ResponseEntity<AdminActionResponse> banUser(
            @PathVariable Long userId,
            @Valid @RequestBody AdminBanRequest request) {
        return ResponseEntity.ok(adminService.banUser(userId, request));
    }

    @PostMapping("/users/{userId}/unban")
    public ResponseEntity<AdminActionResponse> unbanUser(@PathVariable Long userId) {
        return ResponseEntity.ok(adminService.unbanUser(userId));
    }

    @PostMapping("/users/{userId}/verify")
    public ResponseEntity<AdminActionResponse> verifyUser(
            @PathVariable Long userId,
            @Valid @RequestBody AdminVerifyRequest request) {
        return ResponseEntity.ok(adminService.verifyUser(userId, request));
    }

    @PutMapping("/users/{userId}")
    public ResponseEntity<AdminActionResponse> updateUser(
            @PathVariable Long userId,
            @RequestBody AdminUserUpdateRequest request) {
        return ResponseEntity.ok(adminService.updateUser(userId, request));
    }

    @PostMapping("/properties/{propertyId}/review")
    public ResponseEntity<AdminActionResponse> reviewProperty(
            @PathVariable Long propertyId,
            @Valid @RequestBody AdminPropertyReviewRequest request) {
        return ResponseEntity.ok(adminService.reviewProperty(propertyId, request));
    }

    @GetMapping("/audit-logs")
    public ResponseEntity<AuditLogListResponse> getAuditLogs(AuditLogFilterRequest request) {
        return ResponseEntity.ok(adminService.getAuditLogs(request));
    }

    @PutMapping("/settings")
    public ResponseEntity<Map<String, String>> updateSettings(@RequestBody PlatformSettingsRequest request) {
        adminService.updatePlatformSettings(request);
        return ResponseEntity.ok(Map.of("message", "Settings updated."));
    }
}
