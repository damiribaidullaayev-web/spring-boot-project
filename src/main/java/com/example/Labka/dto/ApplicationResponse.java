package com.example.Labka.dto;

import java.time.LocalDateTime;

public class ApplicationResponse {
    private Long id;
    private String userName;           // Имя пользователя
    private String serviceTypeName;    // Тип услуги
    private String status;
    private LocalDateTime createdAt;

    public ApplicationResponse(Long id, String userName, String serviceTypeName, String status, LocalDateTime createdAt) {
        this.id = id;
        this.userName = userName;
        this.serviceTypeName = serviceTypeName;
        this.status = status;
        this.createdAt = createdAt;
    }

    // Геттеры
    public Long getId() { return id; }
    public String getUserName() { return userName; }
    public String getServiceTypeName() { return serviceTypeName; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
