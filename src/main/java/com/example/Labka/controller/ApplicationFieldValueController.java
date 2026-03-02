package com.example.Labka.controller;

import com.example.Labka.dto.ApplicationFieldValueDto;
import com.example.Labka.service.ApplicationFieldValueService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/field-values")
public class ApplicationFieldValueController {

    private final ApplicationFieldValueService afvService;

    public ApplicationFieldValueController(ApplicationFieldValueService afvService) {
        this.afvService = afvService;
    }

    // ------------------- Получить все значения по заявке -------------------
    @GetMapping("/application/{applicationId}")
    public ResponseEntity<List<ApplicationFieldValueDto>> getByApplication(@PathVariable Long applicationId) {
        List<ApplicationFieldValueDto> values = afvService.getByApplicationId(applicationId);
        if (values == null) values = List.of(); // пустой список вместо null
        return ResponseEntity.ok(values);
    }

    // ------------------- Получить одно значение по id -------------------
    @GetMapping("/{id}")
    public ResponseEntity<ApplicationFieldValueDto> getById(@PathVariable Long id) {
        ApplicationFieldValueDto value = afvService.getById(id);
        if (value == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(value);
    }

    // ------------------- Создать новое значение -------------------
    @PostMapping
    public ResponseEntity<ApplicationFieldValueDto> create(@RequestBody ApplicationFieldValueDto dto) {
        ApplicationFieldValueDto created = afvService.create(dto);
        return ResponseEntity.ok(created);
    }

    // ------------------- Обновить значение -------------------
    @PutMapping("/{id}")
    public ResponseEntity<ApplicationFieldValueDto> update(@PathVariable Long id,
                                                           @RequestBody ApplicationFieldValueDto dto) {
        ApplicationFieldValueDto updated = afvService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    // ------------------- Удалить значение -------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        afvService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
