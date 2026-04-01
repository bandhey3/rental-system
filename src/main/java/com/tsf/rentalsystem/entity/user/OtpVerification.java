package com.tsf.rentalsystem.entity.user;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "otp_verifications",
        indexes = {
                @Index(name = "idx_otp_phone",   columnList = "phone"),
                @Index(name = "idx_otp_email",   columnList = "email"),
                @Index(name = "idx_otp_expires", columnList = "expires_at")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OtpVerification extends BaseEntity {

    /**
     * Exactly one of phone/email will be non-null per OTP record.
     */
    @Column(length = 20)
    private String phone;

    @Column(length = 150)
    private String email;

    /**
     * Hashed OTP (BCrypt / SHA-256). Never store plain-text OTP.
     */
    @Column(nullable = false, length = 255)
    private String otp;

    /**
     * OTP purpose. e.g. "REGISTER", "LOGIN", "RESET_PASSWORD", "VERIFY_PHONE"
     */
    @Column(nullable = false, length = 50)
    private String purpose;

    @Column(nullable = false)
    private LocalDateTime expiresAt;

    @Column(nullable = false)
    @Builder.Default
    private Boolean isUsed = false;

    /**
     * Number of failed verification attempts.
     * Lock after 5 attempts to prevent brute force.
     */
    @Column(nullable = false)
    @Builder.Default
    private Integer attempts = 0;

    /** Timestamp when OTP was successfully verified */
    private LocalDateTime verifiedAt;

    // ── Helper Methods ────────────────────────────────────────

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(this.expiresAt);
    }

    public boolean isLocked() {
        return this.attempts >= 5;
    }

    public void incrementAttempts() {
        this.attempts++;
    }

    public void markUsed() {
        this.isUsed = true;
        this.verifiedAt = LocalDateTime.now();
    }
}