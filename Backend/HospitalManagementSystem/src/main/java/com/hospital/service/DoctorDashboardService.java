package com.hospital.service;

import java.util.*;

import org.springframework.stereotype.Service;

import com.hospital.enums.AppointmentStatus;
import com.hospital.model.Appointment;
import com.hospital.repository.AppointmentRepository;

@Service
public class DoctorDashboardService {

    private final AppointmentRepository repo;

    public DoctorDashboardService(AppointmentRepository repo) {
        this.repo = repo;
    }

    // ==========================
    // DASHBOARD CARDS
    // ==========================
    public Map<String, Object> getStats(String email) {

        Map<String, Object> map = new HashMap<>();

        map.put("total",
                repo.countByDoctor_User_Email(email));

        map.put("pending",
                repo.countByDoctor_User_EmailAndStatus(
                        email, AppointmentStatus.PENDING));

        map.put("approved",
                repo.countByDoctor_User_EmailAndStatus(
                        email, AppointmentStatus.APPROVED));

        map.put("completed",
                repo.countByDoctor_User_EmailAndStatus(
                        email, AppointmentStatus.COMPLETED));

        // 💰 Total Earnings
        Double totalEarnings = repo.sumEarningsByDoctor(email);
        map.put("totalEarnings", totalEarnings != null ? totalEarnings : 0.0);

        // 👥 Unique Patients
        Long uniquePatients = repo.countUniquePatientsByDoctor(email);
        map.put("totalPatients", uniquePatients != null ? uniquePatients : 0L);

        return map;
    }

    // ==========================
    // PIE CHART
    // ==========================
    public Map<String, Long> getCaseStatus(String email) {

        Map<String, Long> map = new HashMap<>();

        map.put("PENDING",
                repo.countByDoctor_User_EmailAndStatus(
                        email, AppointmentStatus.PENDING));

        map.put("APPROVED",
                repo.countByDoctor_User_EmailAndStatus(
                        email, AppointmentStatus.APPROVED));

        map.put("COMPLETED",
                repo.countByDoctor_User_EmailAndStatus(
                        email, AppointmentStatus.COMPLETED));

        return map;
    }

    // ==========================
    // LINE CHART
    // ==========================
    public List<Map<String, Object>> getMonthlyCases(String email) {

        List<Object[]> rows = repo.countMonthlyCasesByDoctor(email);
        List<Map<String, Object>> result = new ArrayList<>();

        String[] months = {
                "Jan","Feb","Mar","Apr","May","Jun",
                "Jul","Aug","Sep","Oct","Nov","Dec"
        };

        for (Object[] row : rows) {

            int monthIndex = ((Number) row[0]).intValue() - 1;

            Map<String, Object> map = new HashMap<>();
            map.put("month", months[monthIndex]);
            map.put("count", row[1]);

            result.add(map);
        }

        return result;
    }

    // ==========================
    // 💰 MONTHLY EARNINGS CHART
    // ==========================
    public List<Map<String, Object>> getMonthlyEarnings(String email) {

        List<Object[]> rows = repo.sumMonthlyEarningsByDoctor(email);
        List<Map<String, Object>> result = new ArrayList<>();

        String[] months = {
                "Jan","Feb","Mar","Apr","May","Jun",
                "Jul","Aug","Sep","Oct","Nov","Dec"
        };

        for (Object[] row : rows) {
            int monthIndex = ((Number) row[0]).intValue() - 1;

            Map<String, Object> map = new HashMap<>();
            map.put("month", months[monthIndex]);
            map.put("earnings", row[1]);

            result.add(map);
        }

        return result;
    }

    // ==========================
    // APPOINTMENT LIST
    // ==========================
    public List<Appointment> getAppointments(String email) {
        return repo.findByDoctor_User_Email(email);
    }
}
