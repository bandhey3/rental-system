package com.tsf.rentalsystem.entity.property;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "property_amenities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyAmenity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "property_id", nullable = false)
    private Property property;

    /**
     * Human-readable name. e.g. "Swimming Pool", "24x7 Security", "Power Backup"
     */
    @Column(nullable = false, length = 100)
    private String amenityName;

    /**
     * Icon identifier or URL – can be a Material/FontAwesome icon key
     * or a hosted SVG URL. e.g. "pool", "security", "power"
     */
    @Column(length = 255)
    private String amenityIcon;
}