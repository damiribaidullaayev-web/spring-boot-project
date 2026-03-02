package com.example.Labka.controller;

import com.example.Labka.dto.ApplicationDto;
import com.example.Labka.service.ApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping
    public List<ApplicationDto> getAll() {
        return applicationService.getAllApplicationsDto();
    }

    @GetMapping("/{id}")
    public ApplicationDto getById(@PathVariable Long id) {
        return applicationService.getByIdDto(id);
    }

    @PostMapping
    public ApplicationDto create(@RequestParam Long userId,
                                 @RequestParam Long serviceTypeId) {
        return applicationService.createDto(userId, serviceTypeId);
    }

    @PutMapping("/{id}")
    public ApplicationDto update(@PathVariable Long id,
                                 @RequestParam(required = false) Long userId,
                                 @RequestParam(required = false) Long serviceTypeId,
                                 @RequestParam(required = false) String status,
                                 @RequestParam(required = false) Long changedByUserId) {
        return applicationService.updateDto(id, userId, serviceTypeId, status, changedByUserId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        applicationService.delete(id);
    }
}
