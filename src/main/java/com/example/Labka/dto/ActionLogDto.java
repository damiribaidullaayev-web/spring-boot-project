package com.example.Labka.dto;

import java.time.LocalDateTime;

public class ActionLogDto {

    private Long actionId;
    private Long userId;
    private String userName;
    private String actionType;
    private String description;
    private LocalDateTime createdAt;

    public ActionLogDto(Long actionId, Long userId, String userName, String actionType, String description, LocalDateTime createdAt) {
        this.actionId = actionId;
        this.userId = userId;
        this.userName = userName;
        this.actionType = actionType;
        this.description = description;
        this.createdAt = createdAt;
    }

    // ======= Getters / Setters =======
    public Long getActionId() { return actionId; }
    public Long getUserId() { return userId; }
    public String getUserName() { return userName; }
    public String getActionType() { return actionType; }
    public String getDescription() { return description; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
