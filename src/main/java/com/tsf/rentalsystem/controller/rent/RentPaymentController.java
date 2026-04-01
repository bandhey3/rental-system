package com.tsf.rentalsystem.controller.rent;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.request.rent.RentPaymentRequest;
import com.tsf.rentalsystem.dto.response.rent.RentPaymentHistoryResponse;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.rent.RentPaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/rent-payments")
public class RentPaymentController extends BaseController {

    private final RentPaymentService rentPaymentService;

    public RentPaymentController(UserRepository userRepository, RentPaymentService rentPaymentService) {
        super(userRepository);
        this.rentPaymentService = rentPaymentService;
    }

    @PostMapping
    public ResponseEntity<RentPaymentHistoryResponse.PaymentEntry> record(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody RentPaymentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(rentPaymentService.recordPayment(resolveUserId(ud), request));
    }

    @GetMapping("/rent/{rentId}")
    public ResponseEntity<RentPaymentHistoryResponse> getHistory(
            @PathVariable Long rentId,
            @AuthenticationPrincipal UserDetails ud,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(rentPaymentService.getHistory(rentId, resolveUserId(ud), page, size));
    }
}
