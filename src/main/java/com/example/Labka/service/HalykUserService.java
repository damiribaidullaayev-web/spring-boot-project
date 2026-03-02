package com.example.Labka.service;

import com.example.Labka.dto.UserDto;
import com.example.Labka.entity.HalykUser;
import com.example.Labka.repository.HalykUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HalykUserService {

    private final HalykUserRepository userRepository;

    public HalykUserService(HalykUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ======================= SAVE OR UPDATE =======================
    public HalykUser saveUser(HalykUser user) {
        // Проверка ИИН
        if (user.getIin() != null) {
            Optional<HalykUser> existingByIin = userRepository.findByIin(user.getIin());
            if (existingByIin.isPresent() && !existingByIin.get().getUserId().equals(user.getUserId())) {
                throw new RuntimeException("Пользователь с таким ИИН уже существует");
            }
        }

        // Проверка email
        if (user.getEmail() != null) {
            Optional<HalykUser> existingByEmail = userRepository.findByEmail(user.getEmail());
            if (existingByEmail.isPresent() && !existingByEmail.get().getUserId().equals(user.getUserId())) {
                throw new RuntimeException("Пользователь с таким email уже существует");
            }
        }

        return userRepository.save(user);
    }

    // ======================= GET ALL (ENTITY) =======================
    public List<HalykUser> getAllUsers() {
        return userRepository.findAll();
    }

    // ======================= GET ALL (DTO) =======================
    public List<UserDto> getAllDto() {
        return userRepository.findAll()
                .stream()
                .map(u -> new UserDto(
                        u.getUserId(),
                        u.getFullName(),
                        u.getEmail(),
                        u.getIin(),
                        u.getPhone(),
                        u.getRole()
                ))
                .toList();
    }

    // ======================= GET BY ID =======================
    public Optional<HalykUser> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // ======================= DELETE =======================
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // ======================= GET BY EMAIL =======================
    public Optional<HalykUser> getByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // ======================= GET BY IIN =======================
    public Optional<HalykUser> getByIin(String iin) {
        return userRepository.findByIin(iin);
    }
}
