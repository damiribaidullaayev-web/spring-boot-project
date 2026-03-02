package com.example.Labka.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "APPLICATION")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "APPLICATION_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_ID", nullable = false)
    private HalykUser user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SERVICE_TYPE_ID", nullable = false)
    private ServiceType serviceType;

    @Column(name = "STATUS", nullable = false)
    private String status = "NEW"; // NEW, IN_PROGRESS, COMPLETED, REJECTED

    @Column(name = "CREATED_AT", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // ⛔ ВАЖНО: иначе будет бесконечная рекурсия JSON
    @JsonIgnore
    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ApplicationFieldValue> fieldValues;

    // ⛔ ВАЖНО: иначе будет бесконечная рекурсия JSON
    @JsonIgnore
    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StatusLog> statusLogs;

    // -------------------- Геттеры и сеттеры --------------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public HalykUser getUser() {
        return user;
    }

    public void setUser(HalykUser user) {
        this.user = user;
    }

    public ServiceType getServiceType() {
        return serviceType;
    }

    public void setServiceType(ServiceType serviceType) {
        this.serviceType = serviceType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<ApplicationFieldValue> getFieldValues() {
        return fieldValues;
    }

    public void setFieldValues(List<ApplicationFieldValue> fieldValues) {
        this.fieldValues = fieldValues;
    }

    public List<StatusLog> getStatusLogs() {
        return statusLogs;
    }

    public void setStatusLogs(List<StatusLog> statusLogs) {
        this.statusLogs = statusLogs;
    }
}
