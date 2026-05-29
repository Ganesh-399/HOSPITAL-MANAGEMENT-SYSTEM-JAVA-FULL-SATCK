package com.hospital.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.hospital.dto.AdminUserUpdateRequest;
import com.hospital.dto.PatientDetailsDTO;
import com.hospital.enums.Role;
import com.hospital.model.Doctor;
import com.hospital.model.Patient;
import com.hospital.model.User;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.PatientRepository;
import com.hospital.repository.UserRepository;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminController(
            UserRepository userRepository,
            DoctorRepository doctorRepository,
            PatientRepository patientRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /* ================= VIEW ALL ================= */

    @GetMapping("/doctors")
    public List<User> getAllDoctors() {
        return userRepository.findByRole(Role.DOCTOR);
    }

    @GetMapping("/patients")
    public List<User> getAllPatients() {
        return userRepository.findByRole(Role.PATIENT);
    }

    /* ================= UPDATE ================= */

    @PutMapping("/doctor/{id}")
    public User updateDoctor(
            @PathVariable Long id,
            @RequestBody AdminUserUpdateRequest req) {

        User doctor = userRepository.findByIdAndRole(id, Role.DOCTOR)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));

        doctor.setName(req.getName());
        doctor.setEmail(req.getEmail());
        doctor.setPhone(req.getPhone());

        return userRepository.save(doctor);
    }

    @PutMapping("/patient/{id}")
    public User updatePatient(
            @PathVariable Long id,
            @RequestBody AdminUserUpdateRequest req) {

        User patient = userRepository.findByIdAndRole(id, Role.PATIENT)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));

        patient.setName(req.getName());
        patient.setEmail(req.getEmail());
        patient.setPhone(req.getPhone());

        return userRepository.save(patient);
    }

    /* ================= STATUS ================= */

    @PutMapping("/doctor/{id}/toggle-status")
    public User toggleDoctor(@PathVariable Long id) {

        User doctor = userRepository.findByIdAndRole(id, Role.DOCTOR)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));

        doctor.setEnabled(!doctor.isEnabled());
        return userRepository.save(doctor);
    }

    @PutMapping("/patient/{id}/toggle-status")
    public User togglePatient(@PathVariable Long id) {

        User patient = userRepository.findByIdAndRole(id, Role.PATIENT)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));

        patient.setEnabled(!patient.isEnabled());
        return userRepository.save(patient);
    }

    /* ================= DELETE ================= */

    @DeleteMapping("/user/{id}")
    public void deleteUser(
            @PathVariable Long id,
            @RequestParam Role role) {

        User user = userRepository.findByIdAndRole(id, role)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        userRepository.delete(user);
    }

    /* ================= DETAILS ================= */

    @GetMapping("/doctor/{id}/details")
    public Doctor getDoctorDetails(@PathVariable Long id) {

        return doctorRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
    }

    // ✅ CORRECT: fetch Patient using USER ID
    @GetMapping("/patient/{id}/details")
    public PatientDetailsDTO getPatientDetails(@PathVariable Long id) {

        Patient patient = patientRepository.findByUserId(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));

        return new PatientDetailsDTO(patient.getUser(), patient);
    }

    /* ================= RESET PASSWORD ================= */

    @PutMapping("/user/{id}/reset-password")
    public void resetPassword(
            @PathVariable Long id,
            @RequestParam String newPassword) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
}
