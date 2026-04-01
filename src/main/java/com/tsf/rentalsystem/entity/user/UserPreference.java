package com.tsf.rentalsystem.entity.user;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.enums.PropertyCategory;
import com.tsf.rentalsystem.entity.enums.PropertyType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "user_preferences",
        indexes = {
                @Index(name = "idx_user_preference_user", columnList = "user_id", unique = true)
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserPreference extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    // ── Property Type Preferences ─────────────────────────────
    /**
     * Stored as a PostgreSQL JSON array.
     * e.g. ["APARTMENT", "PG", "STUDIO"]
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    @Builder.Default
    private List<PropertyType> preferredTypes = new ArrayList<>();

    /**
     * Stored as a PostgreSQL JSON array.
     * e.g. ["RESIDENTIAL", "SHARED_LIVING"]
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    @Builder.Default
    private List<PropertyCategory> preferredCategories = new ArrayList<>();

    // ── Budget ────────────────────────────────────────────────
    @Column(precision = 12, scale = 2)
    private BigDecimal maxBudget;

    @Column(precision = 12, scale = 2)
    private BigDecimal minBudget;

    // ── Location Preferences ──────────────────────────────────
    @Column(length = 100)
    private String preferredCity;

    @Column(length = 100)
    private String preferredLocality;

    /** Search radius in kilometres from preferred location */
    @Builder.Default
    private Double preferredRadiusKm = 10.0;

    // ── Notification Preferences ──────────────────────────────
    @Column(nullable = false)
    @Builder.Default
    private Boolean notifyViaWhatsApp = true;

    @Column(nullable = false)
    @Builder.Default
    private Boolean notifyViaSMS = true;

    @Column(nullable = false)
    @Builder.Default
    private Boolean notifyViaEmail = true;

    @Column(nullable = false)
    @Builder.Default
    private Boolean notifyViaInApp = true;

    // ── Property Feature Preferences ─────────────────────────
    private Boolean furnishedOnly;
    private Boolean petFriendlyOnly;
    private Boolean parkingRequired;

    /** Min bedrooms required. null = no preference */
    private Integer minBedrooms;
}