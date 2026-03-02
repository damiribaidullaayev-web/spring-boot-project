package com.example.Labka.dto;

public class UserDto {
    private Long userId;
    private String fullName;
    private String email;
    private String iin;
    private String phone;
    private String role;

    public UserDto(Long userId, String fullName, String email, String iin, String phone, String role) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.iin = iin;
        this.phone = phone;
        this.role = role;
    }

    public Long getUserId() {
        return userId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getIin() {
        return iin;
    }

    public String getPhone() {
        return phone;
    }

    public String getRole() {
        return role;
    }
}
