package com.example.Labka.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "SERVICE_TYPE")
public class ServiceType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SERVICE_TYPE_ID")
    private Long id;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "IS_ACTIVE")
    private Boolean isActive = true;

    // Связь с полями услуги
    @OneToMany(mappedBy = "serviceType", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ServiceField> fields = new ArrayList<>();

    // Связь с заявками
    @OneToMany(mappedBy = "serviceType", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Application> applications = new ArrayList<>();

    // ===== Геттеры и Сеттеры =====
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public List<ServiceField> getFields() { return fields; }
    public void setFields(List<ServiceField> fields) { this.fields = fields; }

    public List<Application> getApplications() { return applications; }
    public void setApplications(List<Application> applications) { this.applications = applications; }

    // ===== Утилиты для удобного добавления элементов =====
    public void addField(ServiceField field) {
        fields.add(field);
        field.setServiceType(this);
    }

    public void removeField(ServiceField field) {
        fields.remove(field);
        field.setServiceType(null);
    }

    public void addApplication(Application application) {
        applications.add(application);
        application.setServiceType(this);
    }

    public void removeApplication(Application application) {
        applications.remove(application);
        application.setServiceType(null);
    }

    // ===== Дополнительный геттер для совместимости с ApplicationService =====
    public Long getServiceTypeId() {
        return this.id;
    }
}
