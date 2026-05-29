package com.hospital.dto;

public class DoctorCaseCountDTO {

    private String doctor;
    private long count;

    public DoctorCaseCountDTO(String doctor, long count) {
        this.doctor = doctor;
        this.count = count;
    }

    public String getDoctor() {
        return doctor;
    }

    public long getCount() {
        return count;
    }
}
