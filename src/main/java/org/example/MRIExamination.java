package org.example;

import java.time.LocalDate;

public class MRIExamination extends Examination {

    private int fieldStrengthTesla;

    public MRIExamination(LocalDate date, int fieldStrengthTesla) {
        super(date);
        this.fieldStrengthTesla = fieldStrengthTesla;

    }
    public int getFieldStrengthTesla() {
        return fieldStrengthTesla;
    }
    @Override
    public String getSummary() {
        return "MRI Examination on " + getDate() + " with field strength of " + fieldStrengthTesla + " Tesla";
    }
}
