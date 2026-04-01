package com.tsf.rentalsystem.entity.user;


import com.tsf.rentalsystem.entity.property.Property;
import com.tsf.rentalsystem.entity.marketing.Subscription;
import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.enums.Role;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "users")
public class User extends BaseEntity {
    private String fullName;
    private String email;              // unique
    private String phone;              // unique
    @Enumerated
    private Role role;     // OWNER | TENANT | ADMIN | AGENT
    private String passwordHash;
    private String profileImageUrl;
    private String googleId;           // OAuth2
    private Double latitude;
    private Double longitude;
    private String city;
    private String state;
    private String country;
    private Boolean isVerified;
    private Boolean isActive;
    private LocalDateTime lastLogin;
    @OneToMany(mappedBy = "owner")
    private List<Property> properties;
    @OneToMany(mappedBy = "user")
    private List<Subscription> subscriptions;
    @OneToOne
    private UserPreference preference;
}
