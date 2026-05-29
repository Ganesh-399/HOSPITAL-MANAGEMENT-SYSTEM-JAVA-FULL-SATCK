package com.hospital.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.AppointmentRequest;
import com.hospital.enums.AppointmentStatus;
import com.hospital.enums.AppointmentTimeSlot;
import com.hospital.model.Appointment;
import com.hospital.service.AppointmentService;
import com.hospital.service.PayPalService;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "http://localhost:5173")
public class AppointmentController {

    private final AppointmentService service;
    private final PayPalService payPalService;

    public AppointmentController(
            AppointmentService service,
            PayPalService payPalService) {
        this.service = service;
        this.payPalService = payPalService;
    }

    // 🔥 BOOK APPOINTMENT (Patient)
    @PostMapping
    public ResponseEntity<?> bookAppointment(
            @RequestBody AppointmentRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        Appointment appointment = new Appointment();
        appointment.setDisease(request.getDisease());
        appointment.setDate(LocalDate.parse(request.getDate()));
        appointment.setTimeSlot(AppointmentTimeSlot.valueOf(request.getTimeSlot()));

        Appointment saved = service.bookAppointment(
                request.getDoctorId(),
                email,
                appointment
        );

        return ResponseEntity.ok(saved);
    }

    // 🔥 GET AVAILABLE SLOTS (for booking form)
    @GetMapping("/available-slots")
    public ResponseEntity<List<AppointmentTimeSlot>> getBookedSlots(
            @RequestParam Long doctorId,
            @RequestParam String date) {

        LocalDate localDate = LocalDate.parse(date);
        List<AppointmentTimeSlot> bookedSlots = service.getBookedSlots(doctorId, localDate);

        return ResponseEntity.ok(bookedSlots);
    }

    // 🔥 CREATE PAYPAL ORDER
    @PostMapping("/{id}/pay/create")
    public ResponseEntity<?> createPayment(@PathVariable Long id)
            throws Exception {

        Appointment a = service.getById(id);

        if (a.getStatus() != AppointmentStatus.APPROVED) {
            return ResponseEntity.badRequest().body("Not approved");
        }

        // Use the locked amount from booking time
        Double amount = a.getAmount();
        if (amount == null || amount <= 0) {
            amount = 10.0; // Fallback if not set
        }
        String orderId = payPalService.createOrder(amount);

        return ResponseEntity.ok(orderId);
    }

    // 🔥 CAPTURE PAYPAL PAYMENT
    @PostMapping("/{id}/pay/capture")
    public ResponseEntity<?> capturePayment(
            @PathVariable Long id,
            @RequestParam String orderId) throws Exception {

        boolean success = payPalService.captureOrder(orderId);

        if (!success) {
            return ResponseEntity.badRequest().body("Payment failed");
        }

        Appointment a = service.getById(id);
        // Amount is already set at booking time, no need to update
        a.setPaid(true);
        a.setStatus(AppointmentStatus.PAID);
        service.save(a);

        return ResponseEntity.ok("Payment successful");
    }
}

