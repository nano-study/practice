package org.example.Head03_OOP.example01;

import org.example.Head03_OOP.example02.Student;

public class OOPGradeManager {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Alice", 90, 95),
                new Student("Bob", 80, 75),
                new Student("Charlie", 85, 88)
        };

        for (Student student : students) {
            System.out.printf("%s 평균: %.1f\n", student.name, student.getAverage());
        }
    }
}
