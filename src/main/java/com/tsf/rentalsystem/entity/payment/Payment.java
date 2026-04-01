package com.tsf.rentalsystem.entity.payment;

import com.tsf.rentalsystem.entity.marketing.Subscription;
import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.enums.PaymentStatus;
import com.tsf.rentalsystem.entity.property.PropertyPromotion;
import com.tsf.rentalsystem.entity.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "payments",
        indexes = {
                @Index(name = "idx_payment_user",              columnList = "user_id"),
                @Index(name = "idx_payment_status",            columnList = "payment_status"),
                @Index(name = "idx_payment_gateway_order",     columnList = "gateway_order_id"),
                @Index(name = "idx_payment_gateway_payment",   columnList = "gateway_payment_id")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment extends BaseEntity {

    // ── Who paid ─────────────────────────────────────────────
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // ── What was paid for (one or the other, not both) ───────
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subscription_id")
    private Subscription subscription;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "promotion_id")
    private PropertyPromotion promotion;

    // ── Amount ───────────────────────────────────────────────
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    /**
     * ISO 4217 currency code. e.g. "INR", "USD"
     */
    @Column(nullable = false, length = 10)
    @Builder.Default
    private String currency = "INR";

    // ── Gateway ──────────────────────────────────────────────
    /**
     * Payment gateway used. e.g. "RAZORPAY", "STRIPE", "MANUAL"
     */
    @Column(nullable = false, length = 30)
    @Builder.Default
    private String gateway = "RAZORPAY";

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    // ── Gateway References ───────────────────────────────────
    /** Order/session ID from gateway (before payment) */
    @Column(name = "gateway_order_id", length = 150)
    private String gatewayOrderId;

    /** Payment ID from gateway (after successful payment) */
    @Column(name = "gateway_payment_id", length = 150)
    private String gatewayPaymentId;

    /** Raw gateway signature for verification */
    @Column(length = 500)
    private String gatewaySignature;

    /** Failure reason if payment failed */
    @Column(length = 500)
    private String failureReason;

    /** Refund ID if payment was refunded */
    @Column(length = 150)
    private String refundId;

    @Column(length = 500)
    private String notes;
}