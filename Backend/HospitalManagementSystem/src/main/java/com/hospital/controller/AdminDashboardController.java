package com.hospital.controller;

import java.util.List;
import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.AppointmentResponse;
import com.hospital.service.AdminDashboardService;
import com.hospital.service.AdminService;

@RestController
@RequestMapping("/api/admin/dashboard")
@CrossOrigin(origins = "http://localhost:5173")
@PreAuthorize("hasRole('ADMIN')")
public class AdminDashboardController {

    private final AdminService adminService;
    private final AdminDashboardService dashboardService;

    public AdminDashboardController(
            AdminService adminService,
            AdminDashboardService dashboardService) {
        this.adminService = adminService;
        this.dashboardService = dashboardService;
    }

    // ==========================
    // DASHBOARD CARDS
    // ==========================
    // Doctors | Patients | Appointments
    @GetMapping("/stats")
    public Map<String, Long> getDashboardStats() {
        return adminService.getDashboardStats();
    }

    // ==========================
    // RECENT APPOINTMENTS TABLE
    // ==========================
    @GetMapping("/recent-appointments")
    public List<AppointmentResponse> getRecentAppointments() {
        return adminService.getRecentAppointments();
    }

    // ==========================
    // PIE CHART → Case Status
    // ==========================
    @GetMapping("/case-status")
    public Map<String, Long> getCaseStatusChart() {
        return dashboardService.getCaseStatus();
    }

    // ==========================
    // BAR CHART → Doctor-wise cases
    // ==========================
    @GetMapping("/doctor-wise-cases")
    public List<Map<String, Object>> getDoctorWiseCases() {
        return dashboardService.getDoctorWiseCases();
    }

    // ==========================
    // LINE CHART → Monthly cases
    // ==========================
    @GetMapping("/monthly-cases")
    public List<Map<String, Object>> getMonthlyCases() {
        return dashboardService.getMonthlyCases();
    }
}
