package com.hospital.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;   // ✅ CORRECT IMPORT
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.hospital.model.Appointment;
import com.hospital.repository.AppointmentRepository;

@PreAuthorize("hasRole('DOCTOR')")
@RestController
@RequestMapping("/api/doctor")
@CrossOrigin(origins = "http://localhost:5173")
public class DoctorController {

    private final AppointmentRepository appointmentRepository;

    public DoctorController(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @GetMapping("/patient/{patientId}/history")
    public List<Appointment> getPatientFullHistory(
            @PathVariable Long patientId,
            Authentication authentication) {

        String doctorEmail = authentication.getName();

        List<Appointment> history =
                appointmentRepository.findByPatient_IdOrderByDateDesc(patientId);

        boolean hasAccess = history.stream()
                .anyMatch(a ->
                        a.getDoctor()
                         .getUser()
                         .getEmail()
                         .equals(doctorEmail)
                );

        if (!hasAccess) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You are not allowed to view this patient's history"
            );
        }

        return history;
    }
}
