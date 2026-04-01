package com.tsf.rentalsystem.controller.communication;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.response.communication.NotificationListResponse;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.communication.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController extends BaseController {

    private final NotificationService notificationService;

    public NotificationController(UserRepository userRepository, NotificationService notificationService) {
        super(userRepository);
        this.notificationService = notificationService;
    }

    @GetMapping
    public ResponseEntity<NotificationListResponse> getAll(
            @AuthenticationPrincipal UserDetails ud,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(notificationService.getByUser(resolveUserId(ud), page, size));
    }

    @PostMapping("/{id}/read")
    public ResponseEntity<Map<String, String>> markRead(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud) {
        notificationService.markRead(id, resolveUserId(ud));
        return ResponseEntity.ok(Map.of("message", "Notification marked as read."));
    }

    @PostMapping("/read-all")
    public ResponseEntity<Map<String, String>> markAllRead(@AuthenticationPrincipal UserDetails ud) {
        notificationService.markAllRead(resolveUserId(ud));
        return ResponseEntity.ok(Map.of("message", "All notifications marked as read."));
    }
}
