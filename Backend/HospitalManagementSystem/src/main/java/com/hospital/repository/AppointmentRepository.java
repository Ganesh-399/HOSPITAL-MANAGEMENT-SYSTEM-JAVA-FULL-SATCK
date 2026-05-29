package com.hospital.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospital.enums.AppointmentStatus;
import com.hospital.enums.AppointmentTimeSlot;
import com.hospital.model.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // ==========================
    // ADMIN DASHBOARD
    // ==========================

    long countByStatus(AppointmentStatus status);

    @Query("""
        SELECT d.name, COUNT(a)
        FROM Appointment a
        JOIN a.doctor d
        GROUP BY d.name
    """)
    List<Object[]> countCasesByDoctor();

    @Query("""
        SELECT FUNCTION('month', a.date), COUNT(a)
        FROM Appointment a
        GROUP BY FUNCTION('month', a.date)
        ORDER BY FUNCTION('month', a.date)
    """)
    List<Object[]> countMonthlyCases();

    // ==========================
    // DOCTOR DASHBOARD
    // ==========================

    long countByDoctor_User_Email(String email);

    long countByDoctor_User_EmailAndStatus(
            String email,
            AppointmentStatus status
    );

    List<Appointment> findByDoctor_User_Email(String email);

    // 🔔 ADD-ON: doctor pending approvals
    List<Appointment> findByDoctor_User_EmailAndStatusOrderByDateAsc(
            String email,
            AppointmentStatus status
    );

    @Query("""
        SELECT FUNCTION('month', a.date), COUNT(a)
        FROM Appointment a
        WHERE a.doctor.user.email = :email
        GROUP BY FUNCTION('month', a.date)
        ORDER BY FUNCTION('month', a.date)
    """)
    List<Object[]> countMonthlyCasesByDoctor(
            @Param("email") String email
    );

    // ==========================
    // PATIENT DASHBOARD
    // ==========================

    long countByPatient_User_Email(String email);

    long countByPatient_User_EmailAndStatus(
            String email,
            AppointmentStatus status
    );

    List<Appointment> findByPatient_User_Email(String email);

    List<Appointment> findByPatient_User_EmailOrderByDateDesc(String email);

    // 💳 ADD-ON: appointments ready for payment
    List<Appointment> findByPatient_User_EmailAndStatus(
            String email,
            AppointmentStatus status
    );

    // ==========================
    // 🔥 DOCTOR → PATIENT FULL HISTORY
    // ==========================

    List<Appointment> findByPatient_IdOrderByDateDesc(Long patientId);

    // ==================================================
    // 🔥🔥 TIME SLOT BOOKING (IMPROVED)
    // ==================================================

    // ❌ block double booking (ANY status)
    boolean existsByDoctor_IdAndDateAndTimeSlot(
            Long doctorId,
            LocalDate date,
            AppointmentTimeSlot timeSlot
    );

    // ✅ ADD-ON: hide slot ONLY after approval or completion
    @Query("""
        SELECT a.timeSlot
        FROM Appointment a
        WHERE a.doctor.id = :doctorId
          AND a.date = :date
          AND a.status <> 'PENDING'
    """)
    List<AppointmentTimeSlot> findBookedSlots(
            @Param("doctorId") Long doctorId,
            @Param("date") LocalDate date
    );

    // 📊 ADD-ON: count approved slots for doctor/day
    long countByDoctor_IdAndDateAndStatus(
            Long doctorId,
            LocalDate date,
            AppointmentStatus status
    );

    // ==========================
    // 💰 DOCTOR EARNINGS
    // ==========================

    // Total earnings for a doctor (sum of amount where paid = true)
    @Query("""
        SELECT COALESCE(SUM(a.amount), 0)
        FROM Appointment a
        WHERE a.doctor.user.email = :email
          AND a.paid = true
    """)
    Double sumEarningsByDoctor(@Param("email") String email);

    // Monthly earnings for a doctor
    @Query("""
        SELECT FUNCTION('month', a.date), COALESCE(SUM(a.amount), 0)
        FROM Appointment a
        WHERE a.doctor.user.email = :email
          AND a.paid = true
        GROUP BY FUNCTION('month', a.date)
        ORDER BY FUNCTION('month', a.date)
    """)
    List<Object[]> sumMonthlyEarningsByDoctor(@Param("email") String email);

    // Count unique patients for a doctor
    @Query("""
        SELECT COUNT(DISTINCT a.patient.id)
        FROM Appointment a
        WHERE a.doctor.user.email = :email
    """)
    Long countUniquePatientsByDoctor(@Param("email") String email);
}
