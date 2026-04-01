package com.tsf.rentalsystem.entity.property;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "viewing_schedules",
        indexes = {
                @Index(name = "idx_viewing_property",   columnList = "property_id"),
                @Index(name = "idx_viewing_tenant",     columnList = "tenant_id"),
                @Index(name = "idx_viewing_scheduled",  columnList = "scheduled_at")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ViewingSchedule extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "property_id", nullable = false)
    private Property property;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tenant_id", nullable = false)
    private User tenant;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @Column(nullable = false)
    private LocalDateTime scheduledAt;

    /**
     * PENDING → CONFIRMED / REJECTED / RESCHEDULED → COMPLETED / NO_SHOW
     */
    @Column(nullable = false, length = 30)
    @Builder.Default
    private String status = "PENDING";

    @Column(length = 500)
    private String tenantNote;

    @Column(length = 500)
    private String ownerNote;

    /** Feedback after viewing is completed */
    @Column(length = 1000)
    private String tenantFeedback;

    private LocalDateTime completedAt;
}