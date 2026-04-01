package com.tsf.rentalsystem.entity.property;

import com.tsf.rentalsystem.entity.marketing.Subscription;
import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.enums.PromotionType;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "property_promotions")
public class PropertyPromotion extends BaseEntity {
    @OneToOne
    private Property property;
    @ManyToOne
    private Subscription subscription;
    @Enumerated
    private PromotionType type;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Integer impressions;
    private Integer clicks;
    private Boolean isActive;
    private Integer priorityScore;   // higher = shown first
}

