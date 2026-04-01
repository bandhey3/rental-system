package com.tsf.rentalsystem.controller.payment;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.request.payment.*;
import com.tsf.rentalsystem.dto.response.payment.*;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.payment.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController extends BaseController {

    private final PaymentService paymentService;

    public PaymentController(UserRepository userRepository, PaymentService paymentService) {
        super(userRepository);
        this.paymentService = paymentService;
    }

    @PostMapping("/initiate")
    public ResponseEntity<PaymentResponse> initiate(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody InitiatePaymentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentService.initiatePayment(resolveUserId(ud), request));
    }

    @PostMapping("/verify")
    public ResponseEntity<PaymentResponse> verify(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody VerifyPaymentRequest request) {
        return ResponseEntity.ok(paymentService.verifyPayment(resolveUserId(ud), request));
    }

    @PostMapping("/refund")
    public ResponseEntity<RefundResponse> refund(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody RefundPaymentRequest request) {
        return ResponseEntity.ok(paymentService.refund(resolveUserId(ud), request));
    }

    @PostMapping("/webhook")
    public ResponseEntity<PaymentWebhookResponse> webhook(
            @RequestHeader(value = "X-Razorpay-Signature", required = false) String signature,
            @RequestBody WebhookPaymentRequest request) {
        return ResponseEntity.ok(paymentService.handleWebhook(signature, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentDetailResponse> getById(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(paymentService.getById(id, resolveUserId(ud)));
    }

    @GetMapping("/my")
    public ResponseEntity<PaymentListResponse> getMyPayments(
            @AuthenticationPrincipal UserDetails ud,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(paymentService.getByUser(resolveUserId(ud), page, size));
    }
}
