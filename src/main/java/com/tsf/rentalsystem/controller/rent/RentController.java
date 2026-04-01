package com.tsf.rentalsystem.controller.rent;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.request.rent.*;
import com.tsf.rentalsystem.dto.response.rent.*;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.rent.RentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/rents")
public class RentController extends BaseController {

    private final RentService rentService;

    public RentController(UserRepository userRepository, RentService rentService) {
        super(userRepository);
        this.rentService = rentService;
    }

    @PostMapping
    public ResponseEntity<RentResponse> create(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody CreateRentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(rentService.create(resolveUserId(ud), request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RentResponse> update(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud,
            @RequestBody UpdateRentRequest request) {
        return ResponseEntity.ok(rentService.update(id, resolveUserId(ud), request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RentDetailResponse> getById(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(rentService.getById(id, resolveUserId(ud)));
    }

    @GetMapping("/tenant")
    public ResponseEntity<RentListResponse> getByTenant(
            @AuthenticationPrincipal UserDetails ud,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(rentService.getByTenant(resolveUserId(ud), page, size));
    }

    @GetMapping("/landlord")
    public ResponseEntity<RentListResponse> getByLandlord(
            @AuthenticationPrincipal UserDetails ud,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(rentService.getByLandlord(resolveUserId(ud), page, size));
    }

    @PostMapping("/{id}/terminate")
    public ResponseEntity<Map<String, String>> terminate(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody TerminateRentRequest request) {
        rentService.terminate(id, resolveUserId(ud), request);
        return ResponseEntity.ok(Map.of("message", "Rent terminated."));
    }

    @PostMapping("/{id}/renew")
    public ResponseEntity<RentResponse> renew(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody RenewRentRequest request) {
        return ResponseEntity.ok(rentService.renew(id, resolveUserId(ud), request));
    }

    @PostMapping("/alerts")
    public ResponseEntity<RentAlertResponse> createAlert(
            @AuthenticationPrincipal UserDetails ud,
            @RequestBody RentAlertRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(rentService.createAlert(resolveUserId(ud), request));
    }

    @DeleteMapping("/alerts/{alertId}")
    public ResponseEntity<Map<String, String>> deleteAlert(
            @PathVariable Long alertId,
            @AuthenticationPrincipal UserDetails ud) {
        rentService.deleteAlert(alertId, resolveUserId(ud));
        return ResponseEntity.ok(Map.of("message", "Alert deleted."));
    }
}
