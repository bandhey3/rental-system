package com.tsf.rentalsystem.entity.property;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "property_inquiries",
        indexes = {
                @Index(name = "idx_inquiry_property", columnList = "property_id"),
                @Index(name = "idx_inquiry_inquirer", columnList = "inquirer_id"),
                @Index(name = "idx_inquiry_status",   columnList = "status")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyInquiry extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "property_id", nullable = false)
    private Property property;

    /** Tenant/user who sent the inquiry */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "inquirer_id", nullable = false)
    private User inquirer;

    @Column(nullable = false, length = 1000)
    private String message;

    /**
     * Inquiry status lifecycle:
     * PENDING → RESPONDED / REJECTED / EXPIRED
     */
    @Column(nullable = false, length = 30)
    @Builder.Default
    private String status = "PENDING";

    /** Owner's reply message */
    @Column(length = 1000)
    private String ownerResponse;

    /** Timestamp when the owner responded */
    private LocalDateTime respondedAt;

    /** Preferred move-in date mentioned by the inquirer */
    private LocalDateTime preferredMoveInDate;

    /**
     * If the inquiry led to a viewing request, link it here.
     * Avoids duplicate inquiries turning into duplicate viewings.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "viewing_schedule_id")
    private ViewingSchedule viewingSchedule;
}