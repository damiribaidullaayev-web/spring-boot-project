package com.example.Labka.controller;

import com.example.Labka.dto.StatusLogDto;
import com.example.Labka.service.StatusLogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class StatusLogViewController {

    private final StatusLogService statusLogService;

    public StatusLogViewController(StatusLogService statusLogService) {
        this.statusLogService = statusLogService;
    }

    @GetMapping("/application/{id}/status-log")
    public String viewStatusLog(@PathVariable Long id, Model model) {
        List<StatusLogDto> logs = statusLogService.getLogsByApplicationId(id);

        model.addAttribute("applicationId", id);
        model.addAttribute("logs", logs);

        return "status-log"; // имя Thymeleaf шаблона
    }
}
