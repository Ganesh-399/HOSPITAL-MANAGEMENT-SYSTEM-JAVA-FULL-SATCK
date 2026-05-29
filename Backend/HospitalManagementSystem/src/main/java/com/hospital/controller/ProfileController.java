package com.hospital.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.hospital.model.Doctor;
import com.hospital.model.Patient;
import com.hospital.model.User;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.PatientRepository;
import com.hospital.repository.UserRepository;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:5173")
public class ProfileController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private DoctorRepository doctorRepo;

    @Autowired
    private PatientRepository patientRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /* =====================================================
                       DOCTOR PROFILE
       ===================================================== */

    @GetMapping("/doctor")
    public Doctor getDoctorProfile(
            @AuthenticationPrincipal UserDetails userDetails) {

        User user = userRepo.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Doctor doctor = doctorRepo.findByUser(user).orElse(new Doctor());
        doctor.setUser(user);

        return doctor;
    }

    @PostMapping("/doctor")
    public Doctor saveDoctorProfile(
            @RequestBody Doctor data,
            @AuthenticationPrincipal UserDetails userDetails) {

        User user = userRepo.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        /* UPDATE USER TABLE */
        if (data.getUser() != null) {
            user.setName(data.getUser().getName());
            user.setPhone(data.getUser().getPhone());
            userRepo.save(user);
        }

        /* UPDATE DOCTOR TABLE */
        Doctor doctor = doctorRepo.findByUser(user).orElse(new Doctor());
        doctor.setUser(user);
        doctor.setQualification(data.getQualification());
        doctor.setExperience(data.getExperience());
        doctor.setConsultationFee(data.getConsultationFee());
        doctor.setHospitalName(data.getHospitalName());
        doctor.setAvailableTimings(data.getAvailableTimings());
        doctor.setProfilePhoto(data.getProfilePhoto());
        // specialization is read-only

        return doctorRepo.save(doctor);
    }

    /* =====================================================
                       PATIENT PROFILE
       ===================================================== */

    @GetMapping("/patient")
    public Patient getPatientProfile(
            @AuthenticationPrincipal UserDetails userDetails) {

        User user = userRepo.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Patient patient = patientRepo.findByUser(user).orElse(new Patient());
        patient.setUser(user);

        return patient;
    }

    @PostMapping("/patient")
    public Patient savePatientProfile(
            @RequestBody Patient data,
            @AuthenticationPrincipal UserDetails userDetails) {

        User user = userRepo.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        /* UPDATE USER TABLE */
        if (data.getUser() != null) {
            user.setName(data.getUser().getName());
            user.setPhone(data.getUser().getPhone());
            userRepo.save(user);
        }

        /* UPDATE PATIENT TABLE */
        Patient patient = patientRepo.findByUser(user).orElse(new Patient());
        patient.setUser(user);
        patient.setAge(data.getAge());
        patient.setDisease(data.getDisease());
        patient.setGender(data.getGender());
        patient.setBloodGroup(data.getBloodGroup());
        patient.setAddress(data.getAddress());
        patient.setProfilePhoto(data.getProfilePhoto());

        return patientRepo.save(patient);
    }

    /* =====================================================
                       PROFILE PHOTO
       ===================================================== */

    @PostMapping("/upload-photo")
    public ResponseEntity<String> uploadPhoto(
            @RequestParam("file") MultipartFile file) throws IOException {

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path uploadPath = Paths.get("uploads/profile");

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Files.write(uploadPath.resolve(fileName), file.getBytes());

        return ResponseEntity.ok(fileName);
    }

    /* =====================================================
                       CHANGE PASSWORD (SECURE)
       ===================================================== */

    @PostMapping("/change-password")
    public ResponseEntity<String> changePassword(
            @RequestParam String oldPassword,
            @RequestParam String newPassword,
            @AuthenticationPrincipal UserDetails userDetails) {

        User user = userRepo.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        /* VERIFY OLD PASSWORD */
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            return ResponseEntity.badRequest()
                    .body("Old password is incorrect");
        }

        /* UPDATE PASSWORD */
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepo.save(user);

        return ResponseEntity.ok("Password changed successfully");
    }
}
