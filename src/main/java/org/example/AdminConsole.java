package org.example;

public class AdminConsole {
    public static void printPatientLog(Patient patient){

        System.out.print("Patient: " + patient.getName() + ":");
        for (Examination exam : patient.getExaminations()) {
            System.out.println(exam.getSummary() + ";");
        }
        System.out.println();

    }
}
