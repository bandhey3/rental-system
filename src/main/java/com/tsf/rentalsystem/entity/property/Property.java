package com.tsf.rentalsystem.entity.property;


import com.tsf.rentalsystem.entity.rent.RentAgreement;
import com.tsf.rentalsystem.entity.review.Review;
import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.enums.*;
import com.tsf.rentalsystem.entity.user.User;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "properties")
public class Property extends BaseEntity {
    @ManyToOne
    private User owner;
    @Enumerated
    private PropertyCategory category;
    @Enumerated
    private PropertyType type;
    @Enumerated
    private RentalDurationType durationType;
    @Enumerated
    private ListingStatus status;
    @Enumerated
    private TenantType preferredTenant;
    private String title;
    private String description;
    private String addressLine1, addressLine2;
    private String city, state, country, pincode;
    private Double latitude, longitude;
    private BigDecimal rentAmount;
    private BigDecimal securityDeposit;
    private Integer bedrooms, bathrooms, floorNumber, totalFloors;
    private Double areaSqFt;
    private Boolean isFurnished, isParkingAvailable, isPetFriendly;
    private Boolean isVerified;
    private Integer viewCount;
    private Integer inquiryCount;
    private LocalDateTime availableFrom;
    @OneToMany(mappedBy = "property")
    private List<PropertyImage> images;
    @OneToMany(mappedBy = "property")
    private List<PropertyAmenity> amenities;
    @OneToMany(mappedBy = "property")
    private List<RentAgreement> agreements;
    @OneToOne
    private PropertyPromotion promotion;
    @OneToMany(mappedBy = "property")
    private List<Review> reviews;
}
