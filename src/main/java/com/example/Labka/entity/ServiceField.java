package com.example.Labka.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "SERVICE_FIELD")
public class ServiceField {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FIELD_ID")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "SERVICE_TYPE_ID", nullable = false)
    private ServiceType serviceType;

    @Column(name = "LABEL", nullable = false)
    private String label;

    @Column(name = "FIELD_TYPE", nullable = false)
    private String fieldType; // text, number, date, file

    @Column(name = "REQUIRED")
    private Boolean required = true;

    @Column(name = "FIELD_ORDER")
    private Integer fieldOrder = 1;

    // геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ServiceType getServiceType() { return serviceType; }
    public void setServiceType(ServiceType serviceType) { this.serviceType = serviceType; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    public String getFieldType() { return fieldType; }
    public void setFieldType(String fieldType) { this.fieldType = fieldType; }
    public Boolean getRequired() { return required; }
    public void setRequired(Boolean required) { this.required = required; }
    public Integer getFieldOrder() { return fieldOrder; }
    public void setFieldOrder(Integer fieldOrder) { this.fieldOrder = fieldOrder; }
}
