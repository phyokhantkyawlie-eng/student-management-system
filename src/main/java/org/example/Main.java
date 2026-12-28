package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Phyo", 3.65));
        students.add(new Student(102, "Kyal", 3.80));
        students.add(new Student(103, "Lucy", 3.40));

        System.out.println("All students:");
        for (Student student : students) {
            System.out.println(student);
        }

        System.out.print("\nEnter a student ID to search for: ");
        int searchId;
        try (Scanner scanner = new Scanner(System.in)) {
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a whole number for the student ID.");
                return;
            }
            searchId = scanner.nextInt();
        }

        Student found = findStudentById(students, searchId);
        if (found != null) {
            System.out.println("\nFound student: " + found);
        } else {
            System.out.println("\nStudent with ID " + searchId + " not found.");
        }

        int removeId = 101;
        boolean removed = students.removeIf(student -> student.getId() == removeId);
        System.out.println("\nRemoved ID " + removeId + ": " + removed);

        System.out.println("\nRemaining students:");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static Student findStudentById(List<Student> students, int targetId) {
        for (Student student : students) {
            if (student.getId() == targetId) {
                return student;
            }
        }
        return null;
    }
}
