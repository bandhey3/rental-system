package com.tsf.rentalsystem.controller.marketing;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.request.marketing.*;
import com.tsf.rentalsystem.dto.response.marketing.*;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.marketing.SubscriptionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/subscriptions")
public class SubscriptionController extends BaseController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(UserRepository userRepository, SubscriptionService subscriptionService) {
        super(userRepository);
        this.subscriptionService = subscriptionService;
    }

    @GetMapping("/plans")
    public ResponseEntity<List<PlanConfigResponse>> getPlans() {
        return ResponseEntity.ok(subscriptionService.getPlans());
    }

    @PostMapping
    public ResponseEntity<SubscriptionResponse> subscribe(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody CreateSubscriptionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(subscriptionService.subscribe(resolveUserId(ud), request));
    }

    @PostMapping("/upgrade")
    public ResponseEntity<SubscriptionResponse> upgrade(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody UpgradeSubscriptionRequest request) {
        return ResponseEntity.ok(subscriptionService.upgrade(resolveUserId(ud), request));
    }

    @PostMapping("/cancel")
    public ResponseEntity<Map<String, String>> cancel(
            @AuthenticationPrincipal UserDetails ud,
            @RequestBody CancelSubscriptionRequest request) {
        subscriptionService.cancel(resolveUserId(ud), request);
        return ResponseEntity.ok(Map.of("message", "Subscription cancelled."));
    }

    @GetMapping("/active")
    public ResponseEntity<SubscriptionDetailResponse> getActive(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(subscriptionService.getActive(resolveUserId(ud)));
    }
}
