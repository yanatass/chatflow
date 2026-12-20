package com.example.chatflow.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "direct_messages")
public class DirectMessage {
    @Id @GeneratedValue private long id;
    @Column(nullable = false, length = 2000)
    private String content;
    @CreationTimestamp
    private Instant sentAt;
    @ManyToOne
    @JoinColumn(nullable = false)
    private User sender;
    @JoinColumn(nullable = false)
    @ManyToOne
    private User receiver;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Instant getSentAt() {
        return sentAt;
    }

    public void setSentAt(Instant sentAt) {
        this.sentAt = sentAt;
    }

    public User getSender() {
        return sender;
    }

    public void setSender(User sender) {
        this.sender = sender;
    }

    public User getReceiver() {
        return receiver;
    }

    public void setReceiver(User receiver) {
        this.receiver = receiver;
    }
}
