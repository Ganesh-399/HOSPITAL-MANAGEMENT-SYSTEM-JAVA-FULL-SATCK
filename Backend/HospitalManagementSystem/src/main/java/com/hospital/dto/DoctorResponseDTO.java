package com.hospital.dto;

public class DoctorResponseDTO {

    private Long id;
    private String name;
    private String specialization;
    private String username;
    private String email;

    public DoctorResponseDTO(
            Long id,
            String name,
            String specialization,
            String username,
            String email
    ) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.username = username;
        this.email = email;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
}
