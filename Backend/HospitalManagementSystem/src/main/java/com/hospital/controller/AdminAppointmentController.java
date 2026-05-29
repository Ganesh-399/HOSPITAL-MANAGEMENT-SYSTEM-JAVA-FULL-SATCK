package com.hospital.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.hospital.enums.AppointmentStatus;
import com.hospital.model.Appointment;
import com.hospital.repository.AppointmentRepository;

@RestController
@RequestMapping("/api/admin/appointments")
@CrossOrigin(origins = "http://localhost:5173")
@PreAuthorize("hasRole('ADMIN')")
public class AdminAppointmentController {

    private final AppointmentRepository appointmentRepository;

    public AdminAppointmentController(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    // ✅ FETCH ALL APPOINTMENTS (ADMIN VIEW)
    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // ✅ UPDATE APPOINTMENT STATUS (PENDING → APPROVED → COMPLETED)
    @PutMapping("/{id}/status")
    public Appointment updateStatus(
            @PathVariable Long id,
            @RequestParam AppointmentStatus status) {

        Appointment appt = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appt.setStatus(status); // ✅ ENUM SAFE
        return appointmentRepository.save(appt);
    }
}
