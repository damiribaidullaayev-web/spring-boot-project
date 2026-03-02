package com.example.Labka.dto;

public class ApplicationFieldValueDto {
    private Long valueId;
    private Long applicationId;
    private Long fieldId;
    private String valueText;

    public ApplicationFieldValueDto() {}

    public ApplicationFieldValueDto(Long valueId, Long applicationId, Long fieldId, String valueText) {
        this.valueId = valueId;
        this.applicationId = applicationId;
        this.fieldId = fieldId;
        this.valueText = valueText;
    }

    // ------------------ Геттеры и сеттеры ------------------
    public Long getValueId() { return valueId; }
    public void setValueId(Long valueId) { this.valueId = valueId; }

    public Long getApplicationId() { return applicationId; }
    public void setApplicationId(Long applicationId) { this.applicationId = applicationId; }

    public Long getFieldId() { return fieldId; }
    public void setFieldId(Long fieldId) { this.fieldId = fieldId; }

    public String getValueText() { return valueText; }
    public void setValueText(String valueText) { this.valueText = valueText; }
}
