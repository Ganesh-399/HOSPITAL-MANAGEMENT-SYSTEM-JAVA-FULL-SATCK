package com.hospital.dto;

import com.hospital.enums.Role;

public class RegisterRequest {

    // COMMON
    private String email;
    private String password;
    private Role role;

    // PATIENT
    private String name;
    private Integer age;
    private String disease;

    // DOCTOR
    private String specialization;

    // ===== GETTERS =====
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }
    public String getName() { return name; }
    public Integer getAge() { return age; }
    public String getDisease() { return disease; }
    public String getSpecialization() { return specialization; }

    // ===== SETTERS =====
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(Role role) { this.role = role; }
    public void setName(String name) { this.name = name; }
    public void setAge(Integer age) { this.age = age; }
    public void setDisease(String disease) { this.disease = disease; }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
