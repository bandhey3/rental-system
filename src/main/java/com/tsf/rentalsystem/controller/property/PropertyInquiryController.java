package com.tsf.rentalsystem.controller.property;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.request.property.PropertyInquiryRequest;
import com.tsf.rentalsystem.dto.response.property.PropertyInquiryResponse;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.property.PropertyInquiryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/inquiries")
public class PropertyInquiryController extends BaseController {

    private final PropertyInquiryService inquiryService;

    public PropertyInquiryController(UserRepository userRepository, PropertyInquiryService inquiryService) {
        super(userRepository);
        this.inquiryService = inquiryService;
    }

    @PostMapping
    public ResponseEntity<PropertyInquiryResponse> create(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody PropertyInquiryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(inquiryService.create(resolveUserId(ud), request));
    }

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<List<PropertyInquiryResponse>> getByProperty(
            @PathVariable Long propertyId,
            @AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(inquiryService.getByProperty(propertyId, resolveUserId(ud)));
    }

    @GetMapping("/my")
    public ResponseEntity<List<PropertyInquiryResponse>> getMyInquiries(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(inquiryService.getByTenant(resolveUserId(ud)));
    }

    @PostMapping("/{inquiryId}/reply")
    public ResponseEntity<PropertyInquiryResponse> reply(
            @PathVariable Long inquiryId,
            @AuthenticationPrincipal UserDetails ud,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(inquiryService.reply(inquiryId, resolveUserId(ud), body.get("message")));
    }

    @PostMapping("/{inquiryId}/close")
    public ResponseEntity<Map<String, String>> close(
            @PathVariable Long inquiryId,
            @AuthenticationPrincipal UserDetails ud) {
        inquiryService.close(inquiryId, resolveUserId(ud));
        return ResponseEntity.ok(Map.of("message", "Inquiry closed."));
    }
}
