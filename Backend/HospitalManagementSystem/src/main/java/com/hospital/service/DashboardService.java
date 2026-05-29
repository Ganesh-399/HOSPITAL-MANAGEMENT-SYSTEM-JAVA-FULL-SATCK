package com.hospital.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.enums.Role;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.UserRepository;

@Service
public class DashboardService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private AppointmentRepository appointmentRepo;

    public Map<String, Long> getDashboardStats() {

        long doctors = userRepo.countByRole(Role.DOCTOR);
        long patients = userRepo.countByRole(Role.PATIENT);
        long appointments = appointmentRepo.count();

        Map<String, Long> stats = new HashMap<>();
        stats.put("doctors", doctors);
        stats.put("patients", patients);
        stats.put("appointments", appointments);

        return stats;
    }
}
