package com.hospital.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.dto.AppointmentResponse;
import com.hospital.enums.*;
import com.hospital.model.*;
import com.hospital.repository.*;

@Service
public class AppointmentService {

    private final AppointmentRepository repo;
    private final DoctorRepository doctorRepo;
    private final PatientRepository patientRepo;
    private final NotificationService notificationService;

    public AppointmentService(
            AppointmentRepository repo,
            DoctorRepository doctorRepo,
            PatientRepository patientRepo,
            NotificationService notificationService) {
        this.repo = repo;
        this.doctorRepo = doctorRepo;
        this.patientRepo = patientRepo;
        this.notificationService = notificationService;
    }

    /* BOOK */
    public Appointment bookAppointment(Long doctorId, String email, Appointment appointment) {

        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Patient patient = patientRepo.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        if (repo.existsByDoctor_IdAndDateAndTimeSlot(
                doctorId, appointment.getDate(), appointment.getTimeSlot())) {
            throw new RuntimeException("Slot already booked");
        }

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setStatus(AppointmentStatus.PENDING);

        // Lock the consultation fee at booking time
        Double consultationFee = doctor.getConsultationFee();
        if (consultationFee == null || consultationFee <= 0) {
            consultationFee = 10.0; // Default fee if not set
        }
        appointment.setAmount(consultationFee);

        Appointment saved = repo.save(appointment);

        notificationService.notifyUser(
                doctor.getUser().getEmail(),
                "New appointment request from " + patient.getUser().getEmail()
        );

        return saved;
    }

    public Appointment approve(Long id) {

        Appointment a = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        a.setStatus(AppointmentStatus.APPROVED);
        Appointment saved = repo.save(a);

        String patientEmail = a.getPatient().getUser().getEmail().trim();

        System.out.println("SENDING PATIENT NOTIFICATION TO: " + patientEmail);

        notificationService.notifyUser(
            patientEmail,
            "Your appointment is approved by Dr " + a.getDoctor().getName()
        );

        return saved;
    }



    /* PAYMENT */
    public Appointment makePayment(Long id) {

        Appointment a = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        if (a.getStatus() != AppointmentStatus.APPROVED) {
            throw new RuntimeException("Payment allowed only after approval");
        }

        // Amount is already set at booking time, no need to update
        a.setPaid(true);
        a.setStatus(AppointmentStatus.PAID);

        Appointment saved = repo.save(a);

        notificationService.notifyUser(
                a.getDoctor().getUser().getEmail(),
                "Payment received for appointment #" + a.getId()
        );

        return saved;
    }

    /* PATIENT DASHBOARD */
    public List<AppointmentResponse> getAppointmentsForPatient(String email) {
        return repo.findByPatient_User_Email(email)
                .stream()
                .map(a -> {
                    AppointmentResponse dto = new AppointmentResponse();
                    dto.setId(a.getId());
                    dto.setDoctorName(a.getDoctor().getName());
                    dto.setDisease(a.getDisease());
                    dto.setDate(a.getDate());
                    dto.setStatus(a.getStatus());
                    dto.setAmount(a.getAmount());
                    dto.setPaymentDone(a.isPaid());
                    // Prescription info (for completed appointments)
                    dto.setDiagnosis(a.getDiagnosis());
                    dto.setPrescription(a.getPrescription());
                    dto.setNotes(a.getNotes());
                    return dto;
                }).toList();
    }

    public List<AppointmentTimeSlot> getBookedSlots(Long doctorId, LocalDate date) {
        return repo.findBookedSlots(doctorId, date);
    }
    
 
    

    public void notifyPatient(Appointment a, String msg) {
        notificationService.notifyUser(
            a.getPatient().getUser().getEmail(),
            msg
        );
    }
    
    public Appointment getById(Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    public Appointment save(Appointment appointment) {
        return repo.save(appointment);
    }


}
