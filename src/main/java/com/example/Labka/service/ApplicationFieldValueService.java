package com.example.Labka.service;

import com.example.Labka.dto.ApplicationFieldValueDto;
import com.example.Labka.entity.Application;
import com.example.Labka.entity.ApplicationFieldValue;
import com.example.Labka.entity.ServiceField;
import com.example.Labka.repository.ApplicationFieldValueRepository;
import com.example.Labka.repository.ApplicationRepository;
import com.example.Labka.repository.ServiceFieldRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicationFieldValueService {

    private final ApplicationFieldValueRepository afvRepository;
    private final ApplicationRepository applicationRepository;
    private final ServiceFieldRepository fieldRepository;

    public ApplicationFieldValueService(ApplicationFieldValueRepository afvRepository,
                                        ApplicationRepository applicationRepository,
                                        ServiceFieldRepository fieldRepository) {
        this.afvRepository = afvRepository;
        this.applicationRepository = applicationRepository;
        this.fieldRepository = fieldRepository;
    }

    // ------------------- Получение всех значений по заявке -------------------
    public List<ApplicationFieldValueDto> getByApplicationId(Long applicationId) {
        return afvRepository.findByApplicationId(applicationId)
                .stream()
                .filter(afv -> afv.getField() != null) // фильтруем null-поля
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // ------------------- Получение одного значения по id -------------------
    public ApplicationFieldValueDto getById(Long id) {
        return afvRepository.findById(id)
                .map(this::toDto)
                .orElse(null); // возвращаем null, если значения нет
    }

    // ------------------- Создание нового значения -------------------
    public ApplicationFieldValueDto create(ApplicationFieldValueDto dto) {
        Application app = applicationRepository.findById(dto.getApplicationId())
                .orElseThrow(() -> new RuntimeException("Application not found"));
        ServiceField field = fieldRepository.findById(dto.getFieldId())
                .orElseThrow(() -> new RuntimeException("Field not found"));

        ApplicationFieldValue afv = new ApplicationFieldValue();
        afv.setApplication(app);
        afv.setField(field);
        afv.setValueText(dto.getValueText());

        return toDto(afvRepository.save(afv));
    }

    // ------------------- Обновление значения -------------------
    public ApplicationFieldValueDto update(Long id, ApplicationFieldValueDto dto) {
        ApplicationFieldValue afv = afvRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Value not found"));

        if (dto.getApplicationId() != null) {
            Application app = applicationRepository.findById(dto.getApplicationId())
                    .orElseThrow(() -> new RuntimeException("Application not found"));
            afv.setApplication(app);
        }

        if (dto.getFieldId() != null) {
            ServiceField field = fieldRepository.findById(dto.getFieldId())
                    .orElseThrow(() -> new RuntimeException("Field not found"));
            afv.setField(field);
        }

        if (dto.getValueText() != null) afv.setValueText(dto.getValueText());

        return toDto(afvRepository.save(afv));
    }

    // ------------------- Удаление значения -------------------
    public void delete(Long id) {
        afvRepository.deleteById(id);
    }

    // ------------------- Преобразование сущности в DTO -------------------
    private ApplicationFieldValueDto toDto(ApplicationFieldValue afv) {
        return new ApplicationFieldValueDto(
                afv.getValueId(),
                afv.getApplication() != null ? afv.getApplication().getId() : null,
                afv.getField() != null ? afv.getField().getId() : null,
                afv.getValueText()
        );
    }
}
