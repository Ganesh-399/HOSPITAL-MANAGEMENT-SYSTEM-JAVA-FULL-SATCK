package com.hospital.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.Patient;
import com.hospital.model.User;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Used when patient logs in
    Optional<Patient> findByUserEmail(String email);

    // Used in profile controller
    Optional<Patient> findByUser(User user);

    // ✅ USED BY ADMIN VIEW (IMPORTANT)
    Optional<Patient> findByUserId(Long userId);
}
