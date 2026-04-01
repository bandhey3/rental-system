package com.tsf.rentalsystem.entity.admin;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Immutable audit trail for all significant system actions.
 * Records are NEVER updated or soft-deleted — only appended.
 *
 * Populated via:
 *  1. @Auditable AOP aspect for service-level actions
 *  2. Hibernate entity listeners for direct DB changes
 *  3. Explicit calls in SecurityService for auth events
 */
@Entity
@Table(name = "audit_logs",
        indexes = {
                @Index(name = "idx_audit_user_id",     columnList = "user_id"),
                @Index(name = "idx_audit_entity",      columnList = "entity_type, entity_id"),
                @Index(name = "idx_audit_action",      columnList = "action"),
                @Index(name = "idx_audit_timestamp",   columnList = "timestamp")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    // ── Actor ─────────────────────────────────────────────────
    /** UUID of the user who performed the action. null for system actions. */
    @Column(name = "user_id")
    private UUID userId;

    /** Resolved username/email for quick display without joins */
    @Column(length = 150)
    private String userEmail;

    // ── Action ────────────────────────────────────────────────
    /**
     * Semantic action name. Examples:
     * USER_REGISTERED, USER_LOGIN, USER_LOGOUT,
     * PROPERTY_CREATED, PROPERTY_UPDATED, PROPERTY_DELETED,
     * AGREEMENT_CREATED, AGREEMENT_SIGNED, AGREEMENT_TERMINATED,
     * PAYMENT_SUCCESS, PAYMENT_FAILED,
     * SUBSCRIPTION_UPGRADED, SUBSCRIPTION_CANCELLED,
     * DOCUMENT_UPLOADED, DOCUMENT_VERIFIED, DOCUMENT_REJECTED,
     * PROMOTION_STARTED, PROMOTION_STOPPED,
     * ADMIN_USER_BANNED, ADMIN_PROPERTY_VERIFIED
     */
    @Column(nullable = false, length = 100)
    private String action;

    // ── Target Entity ─────────────────────────────────────────
    /**
     * Name of the entity class the action was performed on.
     * e.g. "Property", "RentAgreement", "User", "Subscription"
     */
    @Column(name = "entity_type", length = 100)
    private String entityType;

    /** UUID of the target entity record */
    @Column(name = "entity_id")
    private UUID entityId;

    // ── Change Data ───────────────────────────────────────────
    /** JSON snapshot of the entity state BEFORE the action. Null for CREATE actions. */
    @Column(name = "old_value", columnDefinition = "TEXT")
    private String oldValue;

    /** JSON snapshot of the entity state AFTER the action. Null for DELETE actions. */
    @Column(name = "new_value", columnDefinition = "TEXT")
    private String newValue;

    // ── Context ───────────────────────────────────────────────
    @Column(length = 60)
    private String ipAddress;

    @Column(length = 500)
    private String userAgent;

    /** Additional free-form context. e.g. rejection reason, payment gateway ref */
    @Column(length = 1000)
    private String notes;

    // ── Outcome ───────────────────────────────────────────────
    /** Whether the action completed successfully */
    @Column(nullable = false)
    @Builder.Default
    private Boolean success = true;

    /** Error message if success == false */
    @Column(length = 500)
    private String errorMessage;

    // ── Timestamp ─────────────────────────────────────────────
    @Column(nullable = false, updatable = false)
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}