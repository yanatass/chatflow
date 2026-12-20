package com.example.chatflow.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;


@Entity
public class Message {
    @Id
    @GeneratedValue
    private Long id;
    @Column(length = 2000, nullable = false)
    private String content;
    @CreationTimestamp
    private Instant createdAt;

    @ManyToOne
    @JoinColumn(nullable=false)
    private User user;

    @ManyToOne
    @JoinColumn(nullable=false)
    private Channel channel;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Channel getChannel() {
        return channel;
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
    }
}
