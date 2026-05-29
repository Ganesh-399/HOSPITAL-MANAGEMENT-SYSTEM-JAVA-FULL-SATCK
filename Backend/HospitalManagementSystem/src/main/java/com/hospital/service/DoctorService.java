package com.hospital.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.hospital.model.Doctor;
import com.hospital.repository.DoctorRepository;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    // ✅ Save ONLY doctor profile data
    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    // Optional methods
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
}
