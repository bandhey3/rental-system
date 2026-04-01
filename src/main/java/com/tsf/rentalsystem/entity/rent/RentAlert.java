package com.tsf.rentalsystem.entity.rent;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.enums.NotificationEvent;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "rent_alerts")
public class RentAlert extends BaseEntity {
    @ManyToOne
    private RentAgreement agreement;
    @Enumerated
    private NotificationEvent event;
    private LocalDateTime scheduledAt;
    private Boolean isSent;
    private LocalDateTime sentAt;
}

