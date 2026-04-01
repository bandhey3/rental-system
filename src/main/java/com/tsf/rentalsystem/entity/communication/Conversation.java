package com.tsf.rentalsystem.entity.communication;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.property.Property;
import com.tsf.rentalsystem.entity.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "conversations")
public class Conversation extends BaseEntity {
    @ManyToOne
    private User participant1;
    @ManyToOne
    private User participant2;
    @ManyToOne
    private Property property;     // nullable – context property
    private LocalDateTime lastMessageAt;
    @OneToMany(mappedBy = "conversation")
    private List<Message> messages;
}
