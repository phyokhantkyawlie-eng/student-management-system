package studentmanagement.ui;

import studentmanagement.model.Student;
import studentmanagement.service.StudentService;

import java.sql.SQLException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public final class ConsoleMenu {
    private final Scanner input;
    private final StudentService students;

    public ConsoleMenu(Scanner input, StudentService students) {
        this.input = input;
        this.students = students;
    }

    public void run() {
        try {
            while (true) {
                printMenu();
                String choice = prompt("Choose an option: ");
                try {
                    switch (choice) {
                        case "1" -> addStudent();
                        case "2" -> printStudents(students.list());
                        case "3" -> searchById();
                        case "4" -> printStudents(students.findByName(prompt("Name or part of name: ")));
                        case "5" -> updateStudent();
                        case "6" -> deleteStudent();
                        case "0" -> {
                            System.out.println("Goodbye.");
                            return;
                        }
                        default -> System.out.println("Choose a number from the menu.");
                    }
                } catch (IllegalArgumentException error) {
                    System.out.println(error.getMessage());
                } catch (SQLException error) {
                    printDatabaseError(error);
                }
            }
        } catch (NoSuchElementException endOfInput) {
            System.out.println("\nInput ended. Goodbye.");
        }
    }

    private void printMenu() {
        System.out.println("""
                
                Student Management System
                1. Add student
                2. List students
                3. Find student by ID
                4. Find students by name
                5. Update student
                6. Delete student
                0. Exit
                """);
    }

    private void addStudent() throws SQLException {
        String name = prompt("Name: ");
        String email = prompt("Email: ");
        students.add(name, email);
        System.out.println("Student added.");
    }

    private void searchById() throws SQLException {
        students.findById(readNumber("Student ID: "))
                .ifPresentOrElse(this::printStudent, () -> System.out.println("Student not found."));
    }

    private void updateStudent() throws SQLException {
        int id = readNumber("Student ID: ");
        var student = students.findById(id);
        if (student.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        printStudent(student.get());
        String name = prompt("New name (Enter to keep current): ");
        String email = prompt("New email (Enter to keep current): ");
        boolean updated = students.update(id, name.isEmpty() ? student.get().name() : name,
                email.isEmpty() ? student.get().email() : email);
        System.out.println(updated ? "Student updated." : "Student not found.");
    }

    private void deleteStudent() throws SQLException {
        int id = readNumber("Student ID: ");
        var student = students.findById(id);
        if (student.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        printStudent(student.get());
        if (!prompt("Delete this student? Type yes to confirm: ").equalsIgnoreCase("yes")) {
            System.out.println("Deletion canceled.");
            return;
        }
        System.out.println(students.delete(id) ? "Student deleted." : "Student not found.");
    }

    private void printStudents(List<Student> matches) {
        if (matches.isEmpty()) {
            System.out.println("No students found.");
        }
        for (Student student : matches) {
            printStudent(student);
        }
    }

    private void printStudent(Student student) {
        System.out.printf("%d | %s | %s%n", student.id(), student.name(), student.email());
    }

    private int readNumber(String label) {
        try {
            return Integer.parseInt(prompt(label));
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Enter a whole number in the supported range.");
        }
    }

    private String prompt(String label) {
        System.out.print(label);
        System.out.flush();
        return input.nextLine().strip();
    }

    private void printDatabaseError(SQLException error) {
        if (error.getErrorCode() == 1062) {
            System.out.println("A student already has that email.");
        } else {
            System.out.printf("Database operation failed (SQL state %s, error %d).%n",
                    error.getSQLState(), error.getErrorCode());
        }
    }
}
