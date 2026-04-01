package com.tsf.rentalsystem.entity.communication;

import com.tsf.rentalsystem.entity.base.BaseEntity;
import com.tsf.rentalsystem.entity.enums.MessageStatus;
import com.tsf.rentalsystem.entity.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
public class Message extends BaseEntity {
    @ManyToOne
    private Conversation conversation;
    @ManyToOne
    private User sender;
    @ManyToOne
    private User receiver;
    private String content;
    private String mediaUrl;          // image/file attachment
    @Enumerated
    private MessageStatus status; // SENT | DELIVERED | READ
    private LocalDateTime readAt;
}

