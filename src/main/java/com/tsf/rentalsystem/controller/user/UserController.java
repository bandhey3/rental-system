package com.tsf.rentalsystem.controller.user;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.request.user.*;
import com.tsf.rentalsystem.dto.response.user.*;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.user.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/users")
public class UserController extends BaseController {

    private final UserService userService;

    public UserController(UserRepository userRepository, UserService userService) {
        super(userRepository);
        this.userService = userService;
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> getMyProfile(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(userService.getProfile(resolveUserId(ud)));
    }

    @PutMapping("/me")
    public ResponseEntity<UserProfileResponse> updateProfile(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody UpdateProfileRequest request) {
        return ResponseEntity.ok(userService.updateProfile(resolveUserId(ud), request));
    }

    @PostMapping("/me/avatar")
    public ResponseEntity<Map<String, String>> uploadAvatar(
            @AuthenticationPrincipal UserDetails ud,
            @RequestParam("file") MultipartFile file) {
        String url = userService.uploadAvatar(resolveUserId(ud), file);
        return ResponseEntity.ok(Map.of("avatarUrl", url));
    }

    @GetMapping("/me/preferences")
    public ResponseEntity<UserPreferenceResponse> getPreferences(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(userService.getPreferences(resolveUserId(ud)));
    }

    @PutMapping("/me/preferences")
    public ResponseEntity<UserPreferenceResponse> updatePreferences(
            @AuthenticationPrincipal UserDetails ud,
            @RequestBody UpdatePreferenceRequest request) {
        return ResponseEntity.ok(userService.updatePreferences(resolveUserId(ud), request));
    }

    @PutMapping("/me/notification-settings")
    public ResponseEntity<Map<String, String>> updateNotifications(
            @AuthenticationPrincipal UserDetails ud,
            @RequestBody UpdateNotificationSettingsRequest request) {
        userService.updateNotificationSettings(resolveUserId(ud), request);
        return ResponseEntity.ok(Map.of("message", "Notification settings updated."));
    }

    @PostMapping("/me/deactivate")
    public ResponseEntity<Map<String, String>> deactivate(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody DeactivateAccountRequest request) {
        userService.deactivateAccount(resolveUserId(ud), request);
        return ResponseEntity.ok(Map.of("message", "Account deactivated."));
    }

    @GetMapping("/{userId}/profile")
    public ResponseEntity<PublicUserResponse> getPublicProfile(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getPublicProfile(userId));
    }
}
