package com.hospital.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.PatientRegisterRequest;
import com.hospital.enums.Role;
import com.hospital.model.Patient;
import com.hospital.model.User;
import com.hospital.repository.PatientRepository;
import com.hospital.repository.UserRepository;

@RestController
@RequestMapping("/api/register/patient")
@CrossOrigin(origins = "http://localhost:5173")
public class PatientRegistrationController {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public PatientRegistrationController(
            PatientRepository patientRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping
    public ResponseEntity<?> registerPatient(
            @RequestBody PatientRegisterRequest request
    ) {

        // ✅ Email validation
        if (!request.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            return ResponseEntity.badRequest().body("Email must be valid");
        }

        // ✅ Check duplicate email
        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        /* ================= USER TABLE ================= */
        User user = new User();
        user.setName(request.getName()); // 🔥 FIX: STORE NAME IN USERS TABLE
        user.setEmail(request.getEmail().toLowerCase().trim());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.PATIENT);
        user.setEnabled(true);
        userRepository.save(user);

        /* ================= PATIENT TABLE ================= */
        Patient patient = new Patient();
        patient.setName(request.getName());
        patient.setAge(request.getAge());
        patient.setDisease(request.getDisease());
        patient.setUser(user);

        patientRepository.save(patient);

        return ResponseEntity.ok("Patient registered successfully");
    }
}
