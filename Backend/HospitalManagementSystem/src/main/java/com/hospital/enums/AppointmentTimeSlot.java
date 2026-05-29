package com.hospital.enums;

import java.time.LocalTime;

public enum AppointmentTimeSlot {

    SLOT_00_00(LocalTime.of(0, 0)),
    SLOT_01_00(LocalTime.of(1, 0)),
    SLOT_02_00(LocalTime.of(2, 0)),
    SLOT_03_00(LocalTime.of(3, 0)),
    SLOT_04_00(LocalTime.of(4, 0)),
    SLOT_05_00(LocalTime.of(5, 0)),
    SLOT_06_00(LocalTime.of(6, 0)),
    SLOT_07_00(LocalTime.of(7, 0)),
    SLOT_08_00(LocalTime.of(8, 0)),
    SLOT_09_00(LocalTime.of(9, 0)),
    SLOT_10_00(LocalTime.of(10, 0)),
    SLOT_11_00(LocalTime.of(11, 0)),
    SLOT_12_00(LocalTime.of(12, 0)),
    SLOT_13_00(LocalTime.of(13, 0)),
    SLOT_14_00(LocalTime.of(14, 0)),
    SLOT_15_00(LocalTime.of(15, 0)),
    SLOT_16_00(LocalTime.of(16, 0)),
    SLOT_17_00(LocalTime.of(17, 0)),
    SLOT_18_00(LocalTime.of(18, 0)),
    SLOT_19_00(LocalTime.of(19, 0)),
    SLOT_20_00(LocalTime.of(20, 0)),
    SLOT_21_00(LocalTime.of(21, 0)),
    SLOT_22_00(LocalTime.of(22, 0)),
    SLOT_23_00(LocalTime.of(23, 0));

    private final LocalTime time;

    AppointmentTimeSlot(LocalTime time) {
        this.time = time;
    }

    public LocalTime getTime() {
        return time;
    }
}
