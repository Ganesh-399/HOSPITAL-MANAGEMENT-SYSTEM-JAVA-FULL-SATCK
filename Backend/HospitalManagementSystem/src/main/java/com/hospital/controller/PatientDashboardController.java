package com.hospital.controller;

import java.security.Principal;
import java.util.List;
import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.hospital.model.Appointment;
import com.hospital.service.PatientDashboardService;

@RestController
@RequestMapping("/api/patient/dashboard")
@CrossOrigin(origins = "http://localhost:5173")
@PreAuthorize("hasAuthority('ROLE_PATIENT')")
public class PatientDashboardController {

    private final PatientDashboardService service;

    public PatientDashboardController(PatientDashboardService service) {
        this.service = service;
    }

    // Dashboard cards
    @GetMapping("/stats")
    public Map<String, Object> stats(Principal principal) {
        return service.getStats(principal.getName());
    }

    // Appointment history
    @GetMapping("/appointments")
    public List<Appointment> appointments(Principal principal) {
        return service.getAppointments(principal.getName());
    }

    // 🔥 DOCTORS FOR BOOK APPOINTMENT
    @GetMapping("/doctors")
    public List<Map<String, Object>> doctors() {
        return service.getDoctorsForBooking();
    }
}
