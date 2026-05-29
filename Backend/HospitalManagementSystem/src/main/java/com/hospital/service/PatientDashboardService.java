package com.hospital.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.hospital.enums.AppointmentStatus;
import com.hospital.model.Appointment;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.DoctorRepository;

@Service
public class PatientDashboardService {

    private final AppointmentRepository appointmentRepo;
    private final DoctorRepository doctorRepo;

    public PatientDashboardService(
            AppointmentRepository appointmentRepo,
            DoctorRepository doctorRepo
    ) {
        this.appointmentRepo = appointmentRepo;
        this.doctorRepo = doctorRepo;
    }

    /* ================= DASHBOARD CARDS ================= */
    public Map<String, Object> getStats(String email) {

        Map<String, Object> map = new HashMap<>();

        map.put("total",
                appointmentRepo.countByPatient_User_Email(email));

        map.put("pending",
                appointmentRepo.countByPatient_User_EmailAndStatus(
                        email, AppointmentStatus.PENDING));

        map.put("approved",
                appointmentRepo.countByPatient_User_EmailAndStatus(
                        email, AppointmentStatus.APPROVED));

        map.put("completed",
                appointmentRepo.countByPatient_User_EmailAndStatus(
                        email, AppointmentStatus.COMPLETED));

        return map;
    }

    /* ================= APPOINTMENT LIST ================= */
    public List<Appointment> getAppointments(String email) {
        return appointmentRepo.findByPatient_User_Email(email);
    }

    /* ================= DOCTORS FOR BOOKING ================= */
    public List<Map<String, Object>> getDoctorsForBooking() {

        return doctorRepo.findAll()
                .stream()
                .map(doctor -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", doctor.getId());
                    map.put("name", doctor.getName());
                    map.put("specialization", doctor.getSpecialization());
                    return map;
                })
                .collect(Collectors.toList());
    }
}
