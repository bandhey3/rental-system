package com.tsf.rentalsystem.controller.rent;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.request.rent.*;
import com.tsf.rentalsystem.dto.response.rent.RentAgreementResponse;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.rent.RentAgreementService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/rent-agreements")
public class RentAgreementController extends BaseController {

    private final RentAgreementService agreementService;

    public RentAgreementController(UserRepository userRepository, RentAgreementService agreementService) {
        super(userRepository);
        this.agreementService = agreementService;
    }

    @PostMapping
    public ResponseEntity<RentAgreementResponse> create(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody CreateRentAgreementRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(agreementService.create(resolveUserId(ud), request));
    }

    @PostMapping("/sign")
    public ResponseEntity<RentAgreementResponse> sign(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody SignRentAgreementRequest request) {
        return ResponseEntity.ok(agreementService.sign(resolveUserId(ud), request));
    }

    @GetMapping("/rent/{rentId}")
    public ResponseEntity<RentAgreementResponse> getByRent(
            @PathVariable Long rentId,
            @AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(agreementService.getByRent(rentId, resolveUserId(ud)));
    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<Map<String, String>> reject(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud,
            @RequestBody Map<String, String> body) {
        agreementService.reject(id, resolveUserId(ud), body.get("reason"));
        return ResponseEntity.ok(Map.of("message", "Agreement rejected."));
    }
}
