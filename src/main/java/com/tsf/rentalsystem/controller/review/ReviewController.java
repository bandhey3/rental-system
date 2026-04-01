package com.tsf.rentalsystem.controller.review;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.request.review.*;
import com.tsf.rentalsystem.dto.response.review.*;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.review.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/reviews")
public class ReviewController extends BaseController {

    private final ReviewService reviewService;

    public ReviewController(UserRepository userRepository, ReviewService reviewService) {
        super(userRepository);
        this.reviewService = reviewService;
    }

    @PostMapping
    public ResponseEntity<ReviewResponse> create(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody CreateReviewRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reviewService.create(resolveUserId(ud), request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReviewResponse> update(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody UpdateReviewRequest request) {
        return ResponseEntity.ok(reviewService.update(id, resolveUserId(ud), request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud) {
        reviewService.delete(id, resolveUserId(ud));
        return ResponseEntity.ok(Map.of("message", "Review deleted."));
    }

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<ReviewListResponse> getByProperty(
            @PathVariable Long propertyId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(reviewService.getByProperty(propertyId, page, size));
    }

    @GetMapping("/property/{propertyId}/stats")
    public ResponseEntity<ReviewStatsResponse> getStats(@PathVariable Long propertyId) {
        return ResponseEntity.ok(reviewService.getStats(propertyId));
    }

    @PostMapping("/{id}/reply")
    public ResponseEntity<ReviewResponse> reply(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody ReviewReplyRequest request) {
        return ResponseEntity.ok(reviewService.addReply(id, resolveUserId(ud), request));
    }
}
