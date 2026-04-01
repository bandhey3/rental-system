package com.tsf.rentalsystem.entity.review;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.property.Property;
import com.tsf.rentalsystem.entity.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity @Table(name = "reviews")
public class Review extends BaseEntity {
    @ManyToOne
    private Property property;
    @ManyToOne
    private User reviewer;         // tenant
    @ManyToOne
    private User reviewedUser;     // owner (for mutual reviews)
    private Integer rating;           // 1-5
    private String comment;
    private Boolean isOwnerReview;   // owner reviewing tenant or vice versa
    private Boolean isVerifiedStay;  // had active agreement
}
