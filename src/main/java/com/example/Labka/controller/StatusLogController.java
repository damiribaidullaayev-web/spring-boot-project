package com.example.Labka.controller;

import com.example.Labka.dto.StatusLogDto;
import com.example.Labka.service.StatusLogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/status-log")
public class StatusLogController {

    private final StatusLogService statusLogService;

    public StatusLogController(StatusLogService statusLogService) {
        this.statusLogService = statusLogService;
    }

    /**
     * Получение истории статусов заявки по ID
     * GET /api/status-log/{applicationId}
     */
    @GetMapping("/{applicationId}")
    public List<StatusLogDto> getLogs(@PathVariable Long applicationId) {
        return statusLogService.getLogsByApplicationId(applicationId);
    }
}
