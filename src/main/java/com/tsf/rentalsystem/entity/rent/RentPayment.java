package com.tsf.rentalsystem.entity.rent;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "rent_payments",
        indexes = {
                @Index(name = "idx_rent_payment_agreement", columnList = "agreement_id"),
                @Index(name = "idx_rent_payment_status",    columnList = "payment_status"),
                @Index(name = "idx_rent_payment_due_date",  columnList = "due_date")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RentPayment extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "agreement_id", nullable = false)
    private RentAgreement agreement;

    /** Actual rent amount for this cycle (may differ if revised) */
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    /** Date on which payment was received; null until paid */
    private LocalDate paidDate;

    /** Expected due date for this payment cycle */
    @Column(nullable = false)
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    /** Razorpay order ID created before payment */
    @Column(length = 100)
    private String razorpayOrderId;

    /** Razorpay payment ID after successful payment */
    @Column(length = 100)
    private String razorpayPaymentId;

    /** S3 / hosted URL of the generated payment receipt PDF */
    @Column(length = 1000)
    private String receiptUrl;

    /** Optional: remarks from owner or tenant about this payment */
    @Column(length = 500)
    private String remarks;
}