package com.example.Labka.repository;

import com.example.Labka.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    // Если первичный ключ HalykUser называется "iin"
    List<Application> findByUserIin(String iin);

}
