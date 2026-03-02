package com.example.Labka.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "ACTION_LOG")
public class ActionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ACTION_ID")
    private Long actionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_ID")
    private HalykUser user;

    @Column(name = "ACTION_TYPE", nullable = false)
    private String actionType;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "CREATED_AT", updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    // ======= Getters / Setters =======
    public Long getActionId() { return actionId; }

    public HalykUser getUser() { return user; }

    // ✅ Добавляем setUser, чтобы сервис мог устанавливать пользователя
    public void setUser(HalykUser user) {
        this.user = user;
    }

    public String getActionType() { return actionType; }
    public void setActionType(String actionType) { this.actionType = actionType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getCreatedAt() { return createdAt; }
}
