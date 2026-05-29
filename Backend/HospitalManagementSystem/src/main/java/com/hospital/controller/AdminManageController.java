package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hospital.model.*;
import com.hospital.repository.*;

@RestController
@RequestMapping("/api/admin/manage")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminManageController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private DoctorRepository doctorRepo;

    @Autowired
    private PatientRepository patientRepo;

    // ===================== DOCTOR =====================

    // 🔍 Return FULL doctor objects (just like patients)
    @GetMapping("/doctors")
    public List<Doctor> getAllDoctors() {
        return doctorRepo.findAll();   // full doctor object with user inside
    }

    // ✏️ Update doctor data
    @PutMapping("/doctor/{id}")
    public Doctor updateDoctor(@PathVariable Long id, @RequestBody Doctor data) {

        Doctor doctor = doctorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        doctor.setName(data.getName());
        doctor.setSpecialization(data.getSpecialization());
        doctor.setQualification(data.getQualification());
        doctor.setExperience(data.getExperience());
        doctor.setConsultationFee(data.getConsultationFee());
        doctor.setHospitalName(data.getHospitalName());
        doctor.setAvailableTimings(data.getAvailableTimings());

        return doctorRepo.save(doctor);
    }

    // 📌 Doctor full details (same structure as list)
    @GetMapping("/doctor/{id}/details")
    public Doctor getDoctorDetails(@PathVariable Long id) {
        return doctorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
    }

    // ===================== PATIENT =====================

    // 🔍 Return FULL patient objects (already correct)
    @GetMapping("/patients")
    public List<Patient> getAllPatients() {
        return patientRepo.findAll();
    }

    // ✏️ Update patient data
    @PutMapping("/patient/{id}")
    public Patient updatePatient(@PathVariable Long id, @RequestBody Patient data) {

        Patient patient = patientRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        patient.setName(data.getName());
        patient.setAge(data.getAge());
        patient.setDisease(data.getDisease());
        patient.setGender(data.getGender());
        patient.setBloodGroup(data.getBloodGroup());
        patient.setAddress(data.getAddress());

        return patientRepo.save(patient);
    }

    // 📌 Patient full details
    @GetMapping("/patient/{id}/details")
    public Patient getPatientDetails(@PathVariable Long id) {
        return patientRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    // ===================== ENABLE / DISABLE USER =====================

    @PutMapping("/user/{id}/toggle")
    public String toggleUser(@PathVariable Long id) {

        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setEnabled(!user.isEnabled());
        userRepo.save(user);

        return "User status updated";
    }
}
