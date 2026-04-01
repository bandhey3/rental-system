package com.tsf.rentalsystem.entity.common;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.enums.VerificationStatus;
import com.tsf.rentalsystem.entity.property.Property;
import com.tsf.rentalsystem.entity.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "documents",
        indexes = {
                @Index(name = "idx_document_user",     columnList = "user_id"),
                @Index(name = "idx_document_property", columnList = "property_id"),
                @Index(name = "idx_document_status",   columnList = "verification_status")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Document extends BaseEntity {

    // ── Belongs to user OR property (not both required) ───────
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_id")
    private Property property;

    /**
     * Document type.
     * User docs:     "AADHAAR", "PAN", "PASSPORT", "VOTER_ID", "DRIVING_LICENSE"
     * Property docs: "PROPERTY_DEED", "NOC", "TAX_RECEIPT", "ELECTRICITY_BILL",
     *                "RENTAL_AGREEMENT_TEMPLATE", "FLOOR_PLAN"
     */
    @Column(nullable = false, length = 60)
    private String docType;

    /** Original file name uploaded by user */
    @Column(length = 255)
    private String originalFileName;

    /** S3 / MinIO hosted URL */
    @Column(nullable = false, length = 1000)
    private String docUrl;

    /** MIME type. e.g. "application/pdf", "image/jpeg" */
    @Column(length = 100)
    private String mimeType;

    /** File size in bytes */
    private Long fileSizeBytes;

    // ── Verification ──────────────────────────────────────────
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private VerificationStatus verificationStatus = VerificationStatus.PENDING;

    /** Admin user ID who verified or rejected this document */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "verified_by")
    private User verifiedBy;

    private LocalDateTime verifiedAt;

    /** Reason for rejection, if verificationStatus == REJECTED */
    @Column(length = 500)
    private String rejectionReason;

    /** Expiry date of the document (e.g. passport expiry). Nullable. */
    private LocalDateTime expiresAt;
}