package org.example;

import java.time.LocalDate;

public abstract class Examination {
    private LocalDate date;

    public Examination(LocalDate date) {
        this.date = date;
    }
    public LocalDate getDate() {
        return date;
    }
    public abstract String getSummary();
}
