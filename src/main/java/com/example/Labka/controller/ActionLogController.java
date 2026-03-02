package com.example.Labka.controller;

import com.example.Labka.dto.ActionLogDto;
import com.example.Labka.entity.ActionLog;
import com.example.Labka.service.ActionLogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/logs")
public class ActionLogController {

    private final ActionLogService actionLogService;

    public ActionLogController(ActionLogService actionLogService) {
        this.actionLogService = actionLogService;
    }

    // ======================= CREATE =======================
    @PostMapping
    public ResponseEntity<ActionLogDto> createLog(@RequestBody ActionLogDto dto) {
        try {
            ActionLog saved = actionLogService.saveLogFromDto(dto);
            return ResponseEntity.ok(actionLogService.toDto(saved));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    // ======================= GET ALL =======================
    @GetMapping
    public ResponseEntity<List<ActionLogDto>> getAllLogs() {
        List<ActionLog> logs = actionLogService.getAllLogs();
        List<ActionLogDto> dtos = logs.stream()
                .map(actionLogService::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // ======================= GET BY USER =======================
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ActionLogDto>> getLogsByUser(@PathVariable Long userId) {
        List<ActionLog> logs = actionLogService.getLogsByUserId(userId);
        List<ActionLogDto> dtos = logs.stream()
                .map(actionLogService::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // ======================= GET BY ID =======================
    @GetMapping("/{id}")
    public ResponseEntity<ActionLogDto> getLogById(@PathVariable Long id) {
        return actionLogService.getLogById(id)
                .map(actionLogService::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ======================= DELETE =======================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLog(@PathVariable Long id) {
        try {
            actionLogService.deleteLog(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ======================= FILTER BY TYPE =======================
    @GetMapping("/type/{actionType}")
    public ResponseEntity<List<ActionLogDto>> getLogsByType(@PathVariable String actionType) {
        List<ActionLog> logs = actionLogService.getLogsByType(actionType);
        List<ActionLogDto> dtos = logs.stream()
                .map(actionLogService::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
}
