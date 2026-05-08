package com.attendance;

import java.time.LocalDate;

public class AttendanceRecord {
    private String personId;
    private LocalDate date;
    private boolean present;

    public AttendanceRecord(String personId, LocalDate date, boolean present) {
        this.personId = personId;
        this.date = date;
        this.present = present;
    }

    // Getters
    public String getPersonId() {
        return personId;
    }

    public LocalDate getDate() {
        return date;
    }

    public boolean isPresent() {
        return present;
    }
}