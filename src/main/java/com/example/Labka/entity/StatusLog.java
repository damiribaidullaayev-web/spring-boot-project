package com.example.Labka.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDateTime;

@Entity
@Table(name = "STATUS_LOG")
public class StatusLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "LOG_ID")
    private Long logId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "APPLICATION_ID", nullable = false)
    @JsonIgnore // 🔥 КРИТИЧНО
    private Application application;

    @Column(name = "OLD_STATUS")
    private String oldStatus;

    @Column(name = "NEW_STATUS", nullable = false)
    private String newStatus;

    @Column(name = "STATUS", nullable = false)
    private String status; // ← добавлено

    @Column(name = "CHANGED_AT", updatable = false)
    @CreationTimestamp
    private LocalDateTime changedAt;

    @Column(name = "CREATED_AT", updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "CHANGED_BY_USER_ID")
    private Long changedByUserId;

    // ======== Геттеры/Сеттеры ========
    public Long getLogId() { return logId; }
    public Application getApplication() { return application; }
    public void setApplication(Application application) { this.application = application; }
    public String getOldStatus() { return oldStatus; }
    public void setOldStatus(String oldStatus) { this.oldStatus = oldStatus; }
    public String getNewStatus() { return newStatus; }
    public void setNewStatus(String newStatus) { this.newStatus = newStatus; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getChangedAt() { return changedAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Long getChangedByUserId() { return changedByUserId; }
    public void setChangedByUserId(Long changedByUserId) { this.changedByUserId = changedByUserId; }
}
