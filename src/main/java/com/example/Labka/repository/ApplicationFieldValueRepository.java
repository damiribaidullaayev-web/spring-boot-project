package com.example.Labka.repository;

import com.example.Labka.entity.ApplicationFieldValue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationFieldValueRepository extends JpaRepository<ApplicationFieldValue, Long> {
    List<ApplicationFieldValue> findByApplicationId(Long applicationId);
}
