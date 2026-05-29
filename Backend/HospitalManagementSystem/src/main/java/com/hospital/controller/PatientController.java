package com.hospital.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.PatientRegisterRequest;
import com.hospital.enums.Role;
import com.hospital.model.Patient;
import com.hospital.model.User;
import com.hospital.repository.PatientRepository;
import com.hospital.repository.UserRepository;
import com.hospital.service.AppointmentService;

@RestController
@RequestMapping("/api/patient")
@CrossOrigin(origins = "http://localhost:5173")
public class PatientController {

    private final AppointmentService appointmentService;
    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;

    public PatientController(
            AppointmentService appointmentService,
            UserRepository userRepository,
            PatientRepository patientRepository,
            PasswordEncoder passwordEncoder) {

        this.appointmentService = appointmentService;
        this.userRepository = userRepository;
        this.patientRepository = patientRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /* ================= REGISTER PATIENT ================= */
    @PostMapping("/register")
    public ResponseEntity<?> registerPatient(
            @RequestBody PatientRegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        // USER TABLE
        User user = new User();
        user.setName(request.getName());               // ✅ FIX
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.PATIENT);
        user.setEnabled(true);
        userRepository.save(user);

        // PATIENT TABLE
        Patient patient = new Patient();
        patient.setName(request.getName());
        patient.setAge(request.getAge());
        patient.setDisease(request.getDisease());
        patient.setUser(user);
        patientRepository.save(patient);

        return ResponseEntity.ok("Patient registered successfully");
    }

    /* ================= PATIENT DASHBOARD ================= */
    @GetMapping("/appointments")
    public ResponseEntity<?> getMyAppointments(
            @AuthenticationPrincipal UserDetails userDetails) {

        String email = userDetails.getUsername();
        return ResponseEntity.ok(
                appointmentService.getAppointmentsForPatient(email)
        );
    }
}
