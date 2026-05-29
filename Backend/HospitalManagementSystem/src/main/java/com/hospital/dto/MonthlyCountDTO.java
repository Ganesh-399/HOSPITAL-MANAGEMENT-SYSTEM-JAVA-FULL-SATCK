package com.hospital.dto;

public class MonthlyCountDTO {

    private int month;
    private long count;

    public MonthlyCountDTO(int month, long count) {
        this.month = month;
        this.count = count;
    }

    public int getMonth() {
        return month;
    }

    public long getCount() {
        return count;
    }
}
