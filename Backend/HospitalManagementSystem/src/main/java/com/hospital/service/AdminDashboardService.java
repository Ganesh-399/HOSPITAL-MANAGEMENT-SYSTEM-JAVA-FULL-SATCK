package com.hospital.service;

import java.util.*;

import org.springframework.stereotype.Service;

import com.hospital.enums.AppointmentStatus;
import com.hospital.repository.AppointmentRepository;

@Service
public class AdminDashboardService {

    private final AppointmentRepository appointmentRepo;

    public AdminDashboardService(AppointmentRepository appointmentRepo) {
        this.appointmentRepo = appointmentRepo;
    }

    // 🔵 PIE CHART DATA
    public Map<String, Long> getCaseStatus() {
        Map<String, Long> map = new HashMap<>();

        map.put("PENDING", appointmentRepo.countByStatus(AppointmentStatus.PENDING));
        map.put("APPROVED", appointmentRepo.countByStatus(AppointmentStatus.APPROVED));
        map.put("COMPLETED", appointmentRepo.countByStatus(AppointmentStatus.COMPLETED));

        return map;
    }

    // 🟢 BAR CHART DATA
    public List<Map<String, Object>> getDoctorWiseCases() {
        List<Object[]> rows = appointmentRepo.countCasesByDoctor();
        List<Map<String, Object>> result = new ArrayList<>();

        for (Object[] row : rows) {
            Map<String, Object> map = new HashMap<>();
            map.put("doctor", row[0]);
            map.put("count", row[1]);
            result.add(map);
        }
        return result;
    }

    // 🟣 LINE CHART DATA
    public List<Map<String, Object>> getMonthlyCases() {
        List<Object[]> rows = appointmentRepo.countMonthlyCases();
        List<Map<String, Object>> result = new ArrayList<>();

        String[] months = {"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};

        for (Object[] row : rows) {
            int monthIndex = ((Number) row[0]).intValue() - 1;
            Map<String, Object> map = new HashMap<>();
            map.put("month", months[monthIndex]);
            map.put("count", row[1]);
            result.add(map);
        }
        return result;
    }
}
