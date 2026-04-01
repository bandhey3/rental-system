package com.tsf.rentalsystem.entity.property;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "saved_properties",
        uniqueConstraints = {
                @UniqueConstraint(
                        name  = "uk_saved_property_user_property",
                        columnNames = {"user_id", "property_id"}
                )
        },
        indexes = {
                @Index(name = "idx_saved_property_user",     columnList = "user_id"),
                @Index(name = "idx_saved_property_property", columnList = "property_id"),
                @Index(name = "idx_saved_property_saved_at", columnList = "saved_at")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SavedProperty extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "property_id", nullable = false)
    private Property property;

    @Column(nullable = false)
    @Builder.Default
    private LocalDateTime savedAt = LocalDateTime.now();

    /** Optional personal note the tenant attaches to the saved listing */
    @Column(length = 500)
    private String note;
}