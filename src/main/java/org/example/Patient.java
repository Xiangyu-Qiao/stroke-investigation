package org.example;

public class Patient {
    private String name;
    private int age;
    private Examination[] examinations;

    public Patient(String name, int age, Examination[] examinations) {
        this.name = name;
        this.age = age;
        this.examinations = examinations;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public Examination[] getExaminations() {
        return examinations;
    }
}
