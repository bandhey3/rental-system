package com.tsf.rentalsystem.entity.rent;


import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.enums.RentStatus;
import com.tsf.rentalsystem.entity.enums.RentalDurationType;
import com.tsf.rentalsystem.entity.property.Property;
import com.tsf.rentalsystem.entity.user.User;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "rent_agreements")
public class RentAgreement extends BaseEntity {
    @ManyToOne
    private Property property;
    @ManyToOne
    private User tenant;
    @ManyToOne
    private User owner;
    @Enumerated
    private RentStatus status;
    @Enumerated
    private RentalDurationType durationType;
    private BigDecimal monthlyRent;
    private BigDecimal securityDeposit;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private LocalDateTime nextDueDate;
    private Integer noticePeriodDays;       // days before expiry to alert
    private String agreementDocumentUrl;
    private Boolean ownerSigned, tenantSigned;
    private String specialConditions;
    @OneToMany(mappedBy = "agreement")
    private List<RentPayment> payments;
    @OneToMany(mappedBy = "agreement")
    private List<RentAlert> alerts;
}
