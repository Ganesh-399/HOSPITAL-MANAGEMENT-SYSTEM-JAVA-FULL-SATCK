package com.hospital.dto;

import com.hospital.model.Patient;
import com.hospital.model.User;

public class PatientDetailsDTO {

    private User user;
    private Patient patient;

    public PatientDetailsDTO(User user, Patient patient) {
        this.user = user;
        this.patient = patient;
    }

    public User getUser() {
        return user;
    }

    public Patient getPatient() {
        return patient;
    }
}
