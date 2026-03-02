package com.example.Labka.service;

import com.example.Labka.dto.ActionLogDto;
import com.example.Labka.entity.ActionLog;
import com.example.Labka.entity.HalykUser;
import com.example.Labka.repository.ActionLogRepository;
import com.example.Labka.repository.HalykUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActionLogService {

    private final ActionLogRepository logRepository;
    private final HalykUserRepository userRepository;

    public ActionLogService(ActionLogRepository logRepository, HalykUserRepository userRepository) {
        this.logRepository = logRepository;
        this.userRepository = userRepository;
    }

    // ======= DTO маппер =======
    public ActionLogDto toDto(ActionLog log) {
        return new ActionLogDto(
                log.getActionId(),
                log.getUser() != null ? log.getUser().getUserId() : null,
                log.getUser() != null ? log.getUser().getFullName() : "Неизвестный пользователь",
                log.getActionType(),
                log.getDescription(),
                log.getCreatedAt()
        );
    }

    // ======= Создание лога из сущности =======
    public ActionLog saveLog(ActionLog log) {
        if (log.getUser() != null && log.getUser().getUserId() != null) {
            HalykUser user = userRepository.findById(log.getUser().getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found: " + log.getUser().getUserId()));
            log.setUser(user);
        }
        return logRepository.save(log);
    }

    // ======= Создание лога из DTO =======
    public ActionLog saveLogFromDto(ActionLogDto dto) {
        ActionLog log = new ActionLog();
        log.setActionType(dto.getActionType());
        log.setDescription(dto.getDescription());

        if (dto.getUserId() != null) {
            HalykUser user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found: " + dto.getUserId()));
            log.setUser(user);
        }

        return logRepository.save(log);
    }

    // ======= Получение всех логов =======
    public List<ActionLog> getAllLogs() {
        return logRepository.findAll();
    }

    public List<ActionLogDto> getAllLogsDto() {
        return logRepository.findAll().stream().map(this::toDto).toList();
    }

    // ======= Получение логов по пользователю =======
    public List<ActionLog> getLogsByUserId(Long userId) {
        return logRepository.findByUserUserId(userId);
    }

    public List<ActionLogDto> getLogsByUserIdDto(Long userId) {
        return logRepository.findByUserUserId(userId).stream().map(this::toDto).toList();
    }

    // ======= Получение лога по ID =======
    public Optional<ActionLog> getLogById(Long id) {
        return logRepository.findById(id);
    }

    // ======= Удаление лога по ID =======
    public void deleteLog(Long id) {
        logRepository.deleteById(id);
    }

    // ======= Получение логов по типу действия =======
    public List<ActionLog> getLogsByType(String actionType) {
        return logRepository.findByActionType(actionType);
    }

    public List<ActionLogDto> getLogsByTypeDto(String actionType) {
        return logRepository.findByActionType(actionType).stream().map(this::toDto).toList();
    }
}
