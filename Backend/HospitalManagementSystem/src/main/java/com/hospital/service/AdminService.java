package com.hospital.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.hospital.dto.AppointmentResponse;
import com.hospital.enums.Role;
import com.hospital.model.Appointment;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.UserRepository;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final AppointmentRepository appointmentRepository;

    public AdminService(
            UserRepository userRepository,
            AppointmentRepository appointmentRepository) {
        this.userRepository = userRepository;
        this.appointmentRepository = appointmentRepository;
    }

    // ==========================
    // ADMIN DASHBOARD STATS
    // ==========================
    public Map<String, Long> getDashboardStats() {

        Map<String, Long> stats = new HashMap<>();

        stats.put("doctors", userRepository.countByRole(Role.DOCTOR));
        stats.put("patients", userRepository.countByRole(Role.PATIENT));
        stats.put("appointments", appointmentRepository.count());

        return stats;
    }

    // ==========================
    // RECENT APPOINTMENTS ✅ FIXED
    // ==========================
    public List<AppointmentResponse> getRecentAppointments() {

        return appointmentRepository.findAll()
                .stream()
                .sorted((a, b) -> b.getDate().compareTo(a.getDate())) // 🔥 newest first
                .limit(5)
                .map(a -> {
                    AppointmentResponse dto = new AppointmentResponse();

                    dto.setId(a.getId());
                    dto.setDisease(a.getDisease());
                    dto.setDate(a.getDate());
                    dto.setStatus(a.getStatus());

                    // patient name
                    dto.setPatientName(
                            a.getPatient() != null
                                    ? a.getPatient().getName()
                                    : "-"
                    );

                    // doctor name
                    dto.setDoctorName(
                            a.getDoctor() != null
                                    ? a.getDoctor().getName()
                                    : "-"
                    );

                    return dto;
                })
                .collect(Collectors.toList());
    }
}
