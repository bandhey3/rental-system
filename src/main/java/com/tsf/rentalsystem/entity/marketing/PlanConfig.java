package com.tsf.rentalsystem.entity.marketing;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.enums.SubscriptionPlan;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * Stores configurable plan limits and pricing for each SubscriptionPlan tier.
 * Admin can update these values without code changes.
 *
 * One row per SubscriptionPlan enum value.
 */
@Entity
@Table(name = "plan_configs",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_plan_config_plan", columnNames = "plan")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanConfig extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30, unique = true)
    private SubscriptionPlan plan;

    // ── Pricing ───────────────────────────────────
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal monthlyPrice;

    @Column(precision = 10, scale = 2)
    private BigDecimal yearlyPrice;

    /** Discount % applied when paying yearly. e.g. 20.00 = 20% off */
    @Column(precision = 5, scale = 2)
    @Builder.Default
    private BigDecimal yearlyDiscountPercent = BigDecimal.ZERO;

    // ── Listing Limits ────────────────────────────────────────
    /**
     * Max active property listings allowed.
     * -1 = unlimited (ENTERPRISE).
     */
    @Column(nullable = false)
    @Builder.Default
    private Integer maxListings = 2;

    /**
     * Max simultaneously active featured/promoted listing slots.
     * -1 = unlimited.
     */
    @Column(nullable = false)
    @Builder.Default
    private Integer featuredSlots = 0;

    // ── Notification Channels ─────────────────────────────────
    @Column(nullable = false)
    @Builder.Default
    private Boolean whatsappAlerts = false;

    @Column(nullable = false)
    @Builder.Default
    private Boolean smsAlerts = false;

    @Column(nullable = false)
    @Builder.Default
    private Boolean emailAlerts = true;

    @Column(nullable = false)
    @Builder.Default
    private Boolean pushAlerts = true;

    // ── Feature Flags ─────────────────────────────────────────
    /** Access to analytics dashboard */
    @Column(nullable = false)
    @Builder.Default
    private Boolean analytics = false;

    /** Verified badge on profile and listings */
    @Column(nullable = false)
    @Builder.Default
    private Boolean verifiedBadge = false;

    /** Dedicated account manager / priority support */
    @Column(nullable = false)
    @Builder.Default
    private Boolean prioritySupport = false;

    /** Can generate custom-branded rent receipts */
    @Column(nullable = false)
    @Builder.Default
    private Boolean brandedReceipts = false;

    /** Can list COMMERCIAL / INDUSTRIAL property types */
    @Column(nullable = false)
    @Builder.Default
    private Boolean commercialListings = false;

    // ── Sort / Display ────────────────────────────────────────
    /**
     * Display priority in plan selection UI. Higher = shown more prominently.
     * Also used to break ties in recommendation scoring when two promoted
     * properties share the same promotion type.
     */
    @Column(nullable = false)
    @Builder.Default
    private Integer priority = 0;

    /** Short marketing tagline. e.g. "Best for individual landlords" */
    @Column(length = 255)
    private String tagline;

    /** Whether this plan is currently offered to new subscribers */
    @Column(nullable = false)
    @Builder.Default
    private Boolean isActive = true;
}