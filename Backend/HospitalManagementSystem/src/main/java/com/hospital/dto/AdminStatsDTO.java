package com.hospital.dto;

public class AdminStatsDTO {

    private long doctors;
    private long patients;
    private long appointments;

    public AdminStatsDTO(long doctors, long patients, long appointments) {
        this.doctors = doctors;
        this.patients = patients;
        this.appointments = appointments;
    }

    public long getDoctors() {
        return doctors;
    }

    public long getPatients() {
        return patients;
    }

    public long getAppointments() {
        return appointments;
    }
}
