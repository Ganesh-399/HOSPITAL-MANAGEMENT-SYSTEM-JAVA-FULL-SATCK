package com.hospital.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.hospital.enums.AppointmentStatus;
import com.hospital.model.Appointment;
import com.hospital.repository.AppointmentRepository;
import com.hospital.service.AppointmentService;
import com.hospital.service.NotificationService;

@RestController
@RequestMapping("/api/doctor/appointment")
@CrossOrigin(origins = "http://localhost:5173")
@PreAuthorize("hasRole('DOCTOR')")
public class DoctorAppointmentController {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentService appointmentService;
    private final NotificationService notificationService;

    public DoctorAppointmentController(
            AppointmentRepository appointmentRepository,
            AppointmentService appointmentService,
            NotificationService notificationService) {
        this.appointmentRepository = appointmentRepository;
        this.appointmentService = appointmentService;
        this.notificationService = notificationService;
    }

    // ✅ APPROVE APPOINTMENT
    @PutMapping("/{id}/approve")
    public ResponseEntity<?> approveAppointment(@PathVariable Long id) {
        Appointment appointment = appointmentService.approve(id);
        return ResponseEntity.ok(appointment);
    }

    // ✅ DECLINE APPOINTMENT
    @PutMapping("/{id}/decline")
    public ResponseEntity<?> declineAppointment(@PathVariable Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(AppointmentStatus.DECLINED);
        appointmentRepository.save(appointment);

        // Notify patient
        notificationService.notifyUser(
                appointment.getPatient().getUser().getEmail(),
                "Your appointment request has been declined by Dr. " + appointment.getDoctor().getName()
        );

        return ResponseEntity.ok(appointment);
    }

    // ✅ ADD DIAGNOSIS & COMPLETE APPOINTMENT
    @PutMapping("/{id}/diagnosis")
    public ResponseEntity<?> addDiagnosis(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setDiagnosis(body.get("diagnosis"));
        appointment.setPrescription(body.get("prescription"));
        appointment.setNotes(body.get("notes"));
        appointment.setStatus(AppointmentStatus.COMPLETED);

        appointmentRepository.save(appointment);

        // Notify patient
        notificationService.notifyUser(
                appointment.getPatient().getUser().getEmail(),
                "Your appointment with Dr. " + appointment.getDoctor().getName() + " has been completed. Check your diagnosis."
        );

        return ResponseEntity.ok(appointment);
    }
}
