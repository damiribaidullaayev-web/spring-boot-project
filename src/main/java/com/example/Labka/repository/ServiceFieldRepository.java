package com.example.Labka.repository;

import com.example.Labka.entity.ServiceField;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceFieldRepository extends JpaRepository<ServiceField, Long> {

    List<ServiceField> findByServiceType_IdOrderByFieldOrder(Long serviceTypeId);

}
