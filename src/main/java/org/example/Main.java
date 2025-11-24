package org.example;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Examination exam1 = new MRIExamination(
                LocalDate.of(2023, 10, 13),
                2
        );

        Examination exam2 = new BPMeasurement(
                LocalDate.of(2023, 10, 14),
                120, 80, "VST"
        );

        Examination[] examsForJohn = {exam1, exam2};
        Patient John = new Patient("John", 200, examsForJohn);

        AdminConsole.printPatientLog(John);
    }

}