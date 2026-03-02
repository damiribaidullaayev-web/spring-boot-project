package com.example.Labka.dto;

import java.time.LocalDateTime;

public class ApplicationDto {
    private Long id;
    private String userName;
    private Long userId;
    private String serviceTypeName;
    private Long serviceTypeId;
    private String status;
    private LocalDateTime createdAt;

    public ApplicationDto(Long id, String userName, Long userId, String serviceTypeName, Long serviceTypeId,
                          String status, LocalDateTime createdAt) {
        this.id = id;
        this.userName = userName;
        this.userId = userId;
        this.serviceTypeName = serviceTypeName;
        this.serviceTypeId = serviceTypeId;
        this.status = status;
        this.createdAt = createdAt;
    }

    // геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getServiceTypeName() { return serviceTypeName; }
    public void setServiceTypeName(String serviceTypeName) { this.serviceTypeName = serviceTypeName; }

    public Long getServiceTypeId() { return serviceTypeId; }
    public void setServiceTypeId(Long serviceTypeId) { this.serviceTypeId = serviceTypeId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
