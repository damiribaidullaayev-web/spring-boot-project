package com.example.Labka.dto;

import java.time.LocalDateTime;

public class StatusLogDto {

    private Long logId;
    private Long applicationId;
    private String oldStatus;
    private String newStatus;
    private LocalDateTime changedAt;

    public StatusLogDto() {}

    public StatusLogDto(Long logId, Long applicationId, String oldStatus, String newStatus, LocalDateTime changedAt) {
        this.logId = logId;
        this.applicationId = applicationId;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.changedAt = changedAt;
    }

    // ---------- GETTERS / SETTERS ----------
    public Long getLogId() { return logId; }
    public void setLogId(Long logId) { this.logId = logId; }
    public Long getApplicationId() { return applicationId; }
    public void setApplicationId(Long applicationId) { this.applicationId = applicationId; }
    public String getOldStatus() { return oldStatus; }
    public void setOldStatus(String oldStatus) { this.oldStatus = oldStatus; }
    public String getNewStatus() { return newStatus; }
    public void setNewStatus(String newStatus) { this.newStatus = newStatus; }
    public LocalDateTime getChangedAt() { return changedAt; }
    public void setChangedAt(LocalDateTime changedAt) { this.changedAt = changedAt; }
}
