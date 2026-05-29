package com.hospital.dto;

public class PatientRegisterRequest {

    private String name;
    private int age;
    private String disease;
    private String email;
    private String password;

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDisease() { return disease; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setDisease(String disease) { this.disease = disease; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
}
