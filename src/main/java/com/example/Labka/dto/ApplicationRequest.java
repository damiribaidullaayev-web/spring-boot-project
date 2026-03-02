package com.example.Labka.dto;

import java.util.List;

/**
 * DTO для создания новой заявки.
 * Содержит ID пользователя, ID типа услуги и значения полей.
 */
public class ApplicationRequest {

    private Long userId;                 // ID пользователя, который создаёт заявку
    private Long serviceTypeId;          // ID типа услуги
    private List<FieldValueDto> fieldValues; // Значения полей формы

    // ======== Геттеры и сеттеры ========
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getServiceTypeId() { return serviceTypeId; }
    public void setServiceTypeId(Long serviceTypeId) { this.serviceTypeId = serviceTypeId; }

    public List<FieldValueDto> getFieldValues() { return fieldValues; }
    public void setFieldValues(List<FieldValueDto> fieldValues) { this.fieldValues = fieldValues; }

    // ======== Вложенный класс для значений полей ========
    public static class FieldValueDto {
        private Long fieldId;       // ID поля
        private String valueText;   // Значение, введённое пользователем

        // Геттеры и сеттеры
        public Long getFieldId() { return fieldId; }
        public void setFieldId(Long fieldId) { this.fieldId = fieldId; }

        public String getValueText() { return valueText; }
        public void setValueText(String valueText) { this.valueText = valueText; }
    }
}
