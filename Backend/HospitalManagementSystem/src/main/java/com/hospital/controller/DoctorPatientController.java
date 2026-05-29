package com.hospital.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.hospital.model.Appointment;
import com.hospital.model.Patient;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.PatientRepository;

@RestController
@RequestMapping("/api/doctor/patient")
@CrossOrigin(origins = "http://localhost:5173")
@PreAuthorize("hasRole('DOCTOR')")
public class DoctorPatientController {

    private final PatientRepository patientRepo;
    private final AppointmentRepository appointmentRepo;

    public DoctorPatientController(
            PatientRepository patientRepo,
            AppointmentRepository appointmentRepo
    ) {
        this.patientRepo = patientRepo;
        this.appointmentRepo = appointmentRepo;
    }

    /* ================= PATIENT OVERALL DATA ================= */
    @GetMapping("/{patientId}")
    public Map<String, Object> getPatientData(@PathVariable Long patientId) {

        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        List<Appointment> appointments =
                appointmentRepo.findByPatient_User_Email(
                        patient.getUser().getEmail());

        Map<String, Object> response = new HashMap<>();
        response.put("patient", patient);
        response.put("appointments", appointments);

        return response;
    }
}
