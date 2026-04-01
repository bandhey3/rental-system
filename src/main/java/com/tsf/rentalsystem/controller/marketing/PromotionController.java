package com.tsf.rentalsystem.controller.marketing;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.request.marketing.*;
import com.tsf.rentalsystem.dto.response.marketing.*;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.marketing.PromotionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/promotions")
public class PromotionController extends BaseController {

    private final PromotionService promotionService;

    public PromotionController(UserRepository userRepository, PromotionService promotionService) {
        super(userRepository);
        this.promotionService = promotionService;
    }

    @PostMapping
    public ResponseEntity<PromotionResponse> create(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody CreatePromotionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(promotionService.create(resolveUserId(ud), request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PromotionResponse> update(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud,
            @RequestBody UpdatePromotionRequest request) {
        return ResponseEntity.ok(promotionService.update(id, resolveUserId(ud), request));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Map<String, String>> cancel(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud) {
        promotionService.cancel(id, resolveUserId(ud));
        return ResponseEntity.ok(Map.of("message", "Promotion cancelled."));
    }

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<PromotionListResponse> getByProperty(@PathVariable Long propertyId) {
        return ResponseEntity.ok(promotionService.getByProperty(propertyId));
    }

    @PostMapping("/apply")
    public ResponseEntity<PromotionResponse> apply(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody ApplyPromotionRequest request) {
        return ResponseEntity.ok(promotionService.apply(resolveUserId(ud), request));
    }
}
