package com.example.Labka.dto;

public class ServiceFieldResponse {
    private Long id;
    private String label;
    private String fieldType;
    private Boolean required;
    private Integer fieldOrder;
    private Long serviceTypeId;

    public ServiceFieldResponse() {}

    public ServiceFieldResponse(Long id, String label, String fieldType, Boolean required, Integer fieldOrder, Long serviceTypeId) {
        this.id = id;
        this.label = label;
        this.fieldType = fieldType;
        this.required = required;
        this.fieldOrder = fieldOrder;
        this.serviceTypeId = serviceTypeId;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public String getFieldType() { return fieldType; }
    public void setFieldType(String fieldType) { this.fieldType = fieldType; }

    public Boolean getRequired() { return required; }
    public void setRequired(Boolean required) { this.required = required; }

    public Integer getFieldOrder() { return fieldOrder; }
    public void setFieldOrder(Integer fieldOrder) { this.fieldOrder = fieldOrder; }

    public Long getServiceTypeId() { return serviceTypeId; }
    public void setServiceTypeId(Long serviceTypeId) { this.serviceTypeId = serviceTypeId; }
}
