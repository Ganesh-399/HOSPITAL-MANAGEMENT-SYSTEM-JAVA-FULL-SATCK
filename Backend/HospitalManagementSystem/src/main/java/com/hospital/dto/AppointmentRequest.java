package com.hospital.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AppointmentRequest {

    @NotNull(message = "Doctor ID is required")
    private Long doctorId;

    @NotBlank(message = "Appointment date is required")
    private String date;   // YYYY-MM-DD

    @NotBlank(message = "Time slot is required")
    private String timeSlot;   // SLOT_09_00

    @NotBlank(message = "Disease description is required")
    private String disease;

    // Getters
    public Long getDoctorId() { return doctorId; }
    public String getDate() { return date; }
    public String getTimeSlot() { return timeSlot; }
    public String getDisease() { return disease; }

    // Setters
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public void setDate(String date) { this.date = date; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
    public void setDisease(String disease) { this.disease = disease; }
}
