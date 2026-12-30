package org.example;

import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // HashMap lookup by unique ID is O(1) on average. An ArrayList scan is O(n),
        // but an ArrayList preserves insertion order and supports access by index.
        // HashMap does not guarantee iteration order.
        HashMap<Integer, Student> students = new HashMap<>();

        Student phyo = new Student(101, "Phyo", 3.65);
        Student kyal = new Student(102, "Kyal", 3.80);
        Student lucy = new Student(103, "Lucy", 3.40);

        // put() replaces the old value if the ID is already in the map.
        students.put(phyo.getId(), phyo);
        students.put(kyal.getId(), kyal);
        students.put(lucy.getId(), lucy);

        System.out.println("All students (" + students.size() + "):");
        for (Student student : students.values()) {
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
        System.out.println("Contains ID " + searchId + ": " + students.containsKey(searchId));

        Student updatedKyal = new Student(kyal.getId(), kyal.getName(), 3.90);
        students.replace(updatedKyal.getId(), updatedKyal);
        System.out.println("\nUpdated ID " + updatedKyal.getId() + ": "
                + findStudentById(students, updatedKyal.getId()));

        int removeId = 101;
        boolean removed = students.remove(removeId) != null;
        System.out.println("\nRemoved ID " + removeId + ": " + removed);
        System.out.println("Contains ID " + removeId + " after removal: " + students.containsKey(removeId));

        System.out.println("\nRemaining students:");
        for (Student student : students.values()) {
            System.out.println(student);
        }
    }

    private static Student findStudentById(HashMap<Integer, Student> students, Integer targetId) {
        return targetId == null ? null : students.get(targetId);
    }
}
