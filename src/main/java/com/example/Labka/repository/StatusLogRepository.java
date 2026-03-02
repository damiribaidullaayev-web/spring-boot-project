package com.example.Labka.repository;

import com.example.Labka.entity.StatusLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StatusLogRepository extends JpaRepository<StatusLog, Long> {
    List<StatusLog> findByApplicationId(Long applicationId);
}
