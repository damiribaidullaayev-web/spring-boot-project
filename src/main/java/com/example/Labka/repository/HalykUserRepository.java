package com.example.Labka.repository;

import com.example.Labka.entity.HalykUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface HalykUserRepository extends JpaRepository<HalykUser, Long> {
    Optional<HalykUser> findByEmail(String email);
    Optional<HalykUser> findByIin(String iin);  // новый метод
    boolean existsByEmail(String email);
    boolean existsByIin(String iin);
}
