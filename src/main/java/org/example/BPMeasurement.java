package org.example;

import java.time.LocalDate;

public class BPMeasurement extends Examination {
    private int systolic;
    private int diastolic;
    private String duration;

    public BPMeasurement(LocalDate date, int systolic,
                         int diastolic, String duration) {
        super(date);
        this.systolic = systolic;
        this.diastolic = diastolic;
        this.duration = duration;
    }
    public String getDuration() {
        return duration;
    }
    public int getSystolic() {
        return systolic;
    }
    public int getDiastolic() {
        return diastolic;
    }
    @Override
    public String getSummary() {
        return "Blood Pressure Measurement on " + getDate() + "," + duration;

    }
}
