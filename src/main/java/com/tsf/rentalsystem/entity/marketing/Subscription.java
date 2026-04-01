package com.tsf.rentalsystem.entity.marketing;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.enums.SubscriptionPlan;
import com.tsf.rentalsystem.entity.enums.SubscriptionStatus;
import com.tsf.rentalsystem.entity.payment.Payment;
import com.tsf.rentalsystem.entity.user.User;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "subscriptions")
public class Subscription extends BaseEntity {
    @ManyToOne
    private User user;
    @Enumerated
    private SubscriptionPlan plan;
    @Enumerated
    private SubscriptionStatus status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private BigDecimal amountPaid;
    private Integer maxListings;       // from plan
    private Integer maxFeaturedSlots;
    private Boolean whatsappAlertsEnabled;
    private Boolean analyticsEnabled;
    private String razorpaySubscriptionId;
    @OneToMany(mappedBy = "subscription")
    private List<Payment> payments;
}

