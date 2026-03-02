package com.example.Labka.service;

import com.example.Labka.dto.StatusLogDto;
import com.example.Labka.entity.StatusLog;
import com.example.Labka.entity.Application;
import com.example.Labka.repository.StatusLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StatusLogService {

    private final StatusLogRepository statusLogRepository;

    public StatusLogService(StatusLogRepository statusLogRepository) {
        this.statusLogRepository = statusLogRepository;
    }

    // Создание записи в логе
    public StatusLog createLog(Application application, String oldStatus, String newStatus, Long changedByUserId) {

        StatusLog log = new StatusLog();
        log.setApplication(application);
        log.setOldStatus(oldStatus != null ? oldStatus : "Неизвестно");
        log.setNewStatus(newStatus != null ? newStatus : "Неизвестно");
        log.setChangedByUserId(changedByUserId);

        return statusLogRepository.save(log);
    }

    // Получение истории статусов заявки (DTO)
    public List<StatusLogDto> getLogsByApplicationId(Long applicationId) {
        return statusLogRepository.findByApplicationId(applicationId)
                .stream()
                .map(log -> new StatusLogDto(
                        log.getLogId(),
                        log.getApplication().getId(),
                        log.getOldStatus(),
                        log.getNewStatus(),
                        log.getChangedAt()
                ))
                .collect(Collectors.toList());
    }
}
