package com.hospital.dto;

import java.time.LocalDate;
import com.hospital.enums.AppointmentStatus;

public class AppointmentResponse {

    private Long id;
    private String patientName;
    private String doctorName;
    private String disease;
    private LocalDate date;
    private AppointmentStatus status;

    // 🔥 payment info
    private Double amount;
    private Boolean paymentDone;

    // 📋 prescription info
    private String diagnosis;
    private String prescription;
    private String notes;

    public AppointmentResponse() {}

    // ===== getters & setters =====

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getDisease() { return disease; }
    public void setDisease(String disease) { this.disease = disease; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public AppointmentStatus getStatus() { return status; }
    public void setStatus(AppointmentStatus status) { this.status = status; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public Boolean getPaymentDone() { return paymentDone; }
    public void setPaymentDone(Boolean paymentDone) { this.paymentDone = paymentDone; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getPrescription() { return prescription; }
    public void setPrescription(String prescription) { this.prescription = prescription; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
