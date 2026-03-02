package com.example.Labka.repository;

import com.example.Labka.entity.ActionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActionLogRepository extends JpaRepository<ActionLog, Long> {

    // Получение логов по пользователю
    List<ActionLog> findByUserUserId(Long userId);

    // Получение логов по типу действия
    List<ActionLog> findByActionType(String actionType);
}
