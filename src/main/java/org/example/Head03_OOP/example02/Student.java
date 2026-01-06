package org.example.Head03_OOP.example02;

public class Student {
    public String name;
    int mathScore;
    int engScore;

    public Student(String name, int mathScore, int engScore) {
        this.name = name;
        this.mathScore = mathScore;
        this.engScore = engScore;
    }

    public double getAverage() {
        return (mathScore + engScore) / 2.0;
    }
}
