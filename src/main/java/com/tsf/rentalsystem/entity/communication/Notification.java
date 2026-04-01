package com.tsf.rentalsystem.entity.communication;


import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.enums.NotificationChannel;
import com.tsf.rentalsystem.entity.enums.NotificationEvent;
import com.tsf.rentalsystem.entity.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification extends BaseEntity {
    @ManyToOne
    private User user;
    @Enumerated
    private NotificationChannel channel;
    @Enumerated
    private NotificationEvent event;
    private String title, body;
    private String referenceId;       // agreementId / messageId / propertyId
    private Boolean isRead;
    private Boolean isSent;
    private LocalDateTime sentAt;
}
