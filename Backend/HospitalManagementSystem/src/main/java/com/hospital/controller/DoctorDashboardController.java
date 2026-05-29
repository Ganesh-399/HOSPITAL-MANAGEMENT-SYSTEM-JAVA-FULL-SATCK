package com.hospital.controller;

import java.util.List;
import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.hospital.model.Appointment;
import com.hospital.service.DoctorDashboardService;

@RestController
@RequestMapping("/api/doctor/dashboard")
@CrossOrigin(origins = "http://localhost:5173")
@PreAuthorize("hasRole('DOCTOR')")
public class DoctorDashboardController {

    private final DoctorDashboardService service;

    public DoctorDashboardController(DoctorDashboardService service) {
        this.service = service;
    }

    // ==========================
    // DASHBOARD CARDS
    // ==========================
    @GetMapping("/stats")
    public Map<String, Object> getStats(Authentication authentication) {
        String username = authentication.getName();
        return service.getStats(username);
    }

    // ==========================
    // PIE CHART
    // ==========================
    @GetMapping("/case-status")
    public Map<String, Long> getCaseStatus(Authentication authentication) {
        String username = authentication.getName();
        return service.getCaseStatus(username);
    }

    // ==========================
    // LINE CHART
    // ==========================
    @GetMapping("/monthly-cases")
    public List<Map<String, Object>> getMonthlyCases(Authentication authentication) {
        String username = authentication.getName();
        return service.getMonthlyCases(username);
    }

    // ==========================
    // APPOINTMENT LIST
    // ==========================
    @GetMapping("/appointments")
    public List<Appointment> getAppointments(Authentication authentication) {
        String username = authentication.getName();
        return service.getAppointments(username);
    }

    // ==========================
    // 💰 MONTHLY EARNINGS CHART
    // ==========================
    @GetMapping("/monthly-earnings")
    public List<Map<String, Object>> getMonthlyEarnings(Authentication authentication) {
        String username = authentication.getName();
        return service.getMonthlyEarnings(username);
    }

}
