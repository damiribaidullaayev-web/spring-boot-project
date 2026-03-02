package com.example.Labka.controller;

import com.example.Labka.dto.LoginRequest;
import com.example.Labka.dto.UserDto;
import com.example.Labka.entity.HalykUser;
import com.example.Labka.service.HalykUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class HalykUserController {

    private final HalykUserService userService;

    public HalykUserController(HalykUserService userService) {
        this.userService = userService;
    }

    // ======================= LOGIN =======================
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Optional<HalykUser> userOpt = userService.getByEmail(request.getEmail());

        if (userOpt.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Пользователь не найден"));
        }

        HalykUser user = userOpt.get();

        if (!user.getPassword().equals(request.getPassword())) {
            return ResponseEntity.badRequest().body(Map.of("message", "Неверный пароль"));
        }

        Map<String, Object> response = new HashMap<>();
        response.put("userId", user.getUserId());
        response.put("fullName", user.getFullName() != null ? user.getFullName() : "");
        response.put("email", user.getEmail() != null ? user.getEmail() : "");
        response.put("iin", user.getIin() != null ? user.getIin() : "");
        response.put("phone", user.getPhone() != null ? user.getPhone() : "");
        response.put("role", user.getRole() != null ? user.getRole() : "");
        response.put("avatar", user.getAvatar() != null ? user.getAvatar() : "");

        return ResponseEntity.ok(response);
    }

    // ======================= REGISTER =======================
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody HalykUser user) {
        try {
            HalykUser savedUser = userService.saveUser(user);
            Map<String, Object> response = new HashMap<>();
            response.put("userId", savedUser.getUserId());
            response.put("fullName", savedUser.getFullName());
            response.put("role", savedUser.getRole());
            response.put("avatar", savedUser.getAvatar());
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    // ======================= UPDATE USER =======================
    @PutMapping("/{userId}")
    public ResponseEntity<?> updateUser(@PathVariable Long userId, @RequestBody HalykUser updatedUser) {
        Optional<HalykUser> userOpt = userService.getUserById(userId);
        if (userOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        HalykUser user = userOpt.get();
        user.setFullName(updatedUser.getFullName());
        user.setEmail(updatedUser.getEmail());
        user.setIin(updatedUser.getIin());
        user.setPhone(updatedUser.getPhone());
        user.setAvatar(updatedUser.getAvatar()); // добавлено сохранение аватара

        try {
            userService.saveUser(user); // saveUser теперь проверяет на ИИН/email корректно
            return ResponseEntity.ok(Map.of("message", "Профиль успешно обновлен"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    // ======================= GET CURRENT USER =======================
    @GetMapping("/me/{userId}")
    public ResponseEntity<?> getCurrentUser(@PathVariable Long userId) {
        Optional<HalykUser> userOpt = userService.getUserById(userId);

        if (userOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        HalykUser user = userOpt.get();
        Map<String, Object> response = new HashMap<>();
        response.put("userId", user.getUserId());
        response.put("fullName", user.getFullName() != null ? user.getFullName() : "");
        response.put("email", user.getEmail() != null ? user.getEmail() : "");
        response.put("iin", user.getIin() != null ? user.getIin() : "");
        response.put("phone", user.getPhone() != null ? user.getPhone() : "");
        response.put("role", user.getRole() != null ? user.getRole() : "");
        response.put("avatar", user.getAvatar() != null ? user.getAvatar() : "");

        return ResponseEntity.ok(response);
    }

    // ======================= GET ALL USERS =======================
    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto> users = userService.getAllDto();
        return ResponseEntity.ok(users);
    }
}
