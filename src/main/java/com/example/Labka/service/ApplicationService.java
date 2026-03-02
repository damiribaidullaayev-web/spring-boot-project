package com.example.Labka.service;

import com.example.Labka.dto.ApplicationDto;
import com.example.Labka.entity.Application;
import com.example.Labka.entity.HalykUser;
import com.example.Labka.entity.ServiceType;
import com.example.Labka.entity.StatusLog;
import com.example.Labka.repository.ApplicationRepository;
import com.example.Labka.repository.HalykUserRepository;
import com.example.Labka.repository.ServiceTypeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final HalykUserRepository userRepository;
    private final ServiceTypeRepository serviceTypeRepository;

    public ApplicationService(ApplicationRepository applicationRepository,
                              HalykUserRepository userRepository,
                              ServiceTypeRepository serviceTypeRepository) {
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
        this.serviceTypeRepository = serviceTypeRepository;
    }

    // ======================= DTO Маппер =======================
    public ApplicationDto toDto(Application a) {
        return new ApplicationDto(
                a.getId(),
                a.getUser() != null ? a.getUser().getFullName() : "Неизвестный пользователь",
                a.getUser() != null ? a.getUser().getUserId() : null,
                a.getServiceType() != null ? a.getServiceType().getName() : "Не указан",
                a.getServiceType() != null ? a.getServiceType().getServiceTypeId() : null,
                a.getStatus(),
                a.getCreatedAt()
        );
    }

    // ======================= GET LIST =======================
    public List<ApplicationDto> getAllApplicationsDto() {
        return applicationRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    // ======================= GET BY ID =======================
    public ApplicationDto getByIdDto(Long id) {
        Application a = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        return toDto(a);
    }

    // ======================= CREATE =======================
    public Application create(Long userId, Long serviceTypeId) {
        HalykUser user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        ServiceType type = serviceTypeRepository.findById(serviceTypeId)
                .orElseThrow(() -> new RuntimeException("ServiceType not found: " + serviceTypeId));

        Application app = new Application();
        app.setUser(user);
        app.setServiceType(type);
        app.setStatus("NEW");
        app.setCreatedAt(LocalDateTime.now());

        return applicationRepository.save(app);
    }

    public ApplicationDto createDto(Long userId, Long serviceTypeId) {
        return toDto(create(userId, serviceTypeId));
    }

    // ======================= UPDATE =======================
    public Application update(Long id, Long userId, Long serviceTypeId, String status, Long changedByUserId) {
        Application app = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        String oldStatus = app.getStatus(); // старый статус

        if (userId != null) {
            HalykUser user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            app.setUser(user);
        }

        if (serviceTypeId != null) {
            ServiceType type = serviceTypeRepository.findById(serviceTypeId)
                    .orElseThrow(() -> new RuntimeException("ServiceType not found"));
            app.setServiceType(type);
        }

        if (status != null && !status.equals(oldStatus)) {
            app.setStatus(status);

            // --- Добавляем запись в StatusLog ---
            StatusLog log = new StatusLog();
            log.setApplication(app);
            log.setOldStatus(oldStatus);
            log.setNewStatus(status);
            log.setStatus(status); // ← обязательно для NOT NULL
            log.setChangedByUserId(changedByUserId);
            // changedAt не устанавливаем — Hibernate сам проставит @CreationTimestamp
            app.getStatusLogs().add(log);
        }

        return applicationRepository.save(app);
    }

    // Перегрузка для вызова без changedByUserId
    public ApplicationDto updateDto(Long id, Long userId, Long serviceTypeId, String status) {
        return updateDto(id, userId, serviceTypeId, status, null);
    }

    public ApplicationDto updateDto(Long id, Long userId, Long serviceTypeId, String status, Long changedByUserId) {
        return toDto(update(id, userId, serviceTypeId, status, changedByUserId));
    }

    // ======================= DELETE =======================
    public void delete(Long id) {
        applicationRepository.deleteById(id);
    }
}