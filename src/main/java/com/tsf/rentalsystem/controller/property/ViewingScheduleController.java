package com.tsf.rentalsystem.controller.property;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.request.property.*;
import com.tsf.rentalsystem.dto.response.property.ViewingScheduleResponse;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.property.ViewingScheduleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/viewings")
public class ViewingScheduleController extends BaseController {

    private final ViewingScheduleService viewingService;

    public ViewingScheduleController(UserRepository userRepository, ViewingScheduleService viewingService) {
        super(userRepository);
        this.viewingService = viewingService;
    }

    @PostMapping
    public ResponseEntity<ViewingScheduleResponse> create(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody CreateViewingScheduleRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(viewingService.create(resolveUserId(ud), request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ViewingScheduleResponse> update(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud,
            @RequestBody UpdateViewingScheduleRequest request) {
        return ResponseEntity.ok(viewingService.update(id, resolveUserId(ud), request));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Map<String, String>> cancel(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud) {
        viewingService.cancel(id, resolveUserId(ud));
        return ResponseEntity.ok(Map.of("message", "Viewing cancelled."));
    }

    @GetMapping("/my")
    public ResponseEntity<List<ViewingScheduleResponse>> getMy(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(viewingService.getByTenant(resolveUserId(ud)));
    }

    @GetMapping("/landlord")
    public ResponseEntity<List<ViewingScheduleResponse>> getLandlordViewings(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(viewingService.getByLandlord(resolveUserId(ud)));
    }

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<List<ViewingScheduleResponse>> getByProperty(@PathVariable Long propertyId) {
        return ResponseEntity.ok(viewingService.getByProperty(propertyId));
    }
}
