package com.hospital.dto;

public class DoctorRegisterRequest {

    private String name;
    private String email;
    private String password;
    private String specialization;

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getSpecialization() { return specialization; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
