package studentmanagement.ui;

import studentmanagement.model.Course;
import studentmanagement.model.Student;
import studentmanagement.service.CourseService;
import studentmanagement.service.EnrollmentService;
import studentmanagement.service.StudentService;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public final class ConsoleMenu {
    private final Scanner input;
    private final StudentService students;

    private final CourseService courses;
    private final EnrollmentService enrollments;

    public ConsoleMenu(Scanner input, StudentService students, CourseService courses,
                       EnrollmentService enrollments) {
        this.input = input;
        this.students = students;
        this.courses = courses;
        this.enrollments = enrollments;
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
                        case "7" -> addCourse();
                        case "8" -> listCourses();
                        case "9" -> updateCourse();
                        case "10" -> deleteCourse();
                        case "11" -> enrollStudent();
                        case "12" -> saveGrade();
                        case "13" -> showGpa();
                        case "0" -> {
                            System.out.println("Goodbye.");
                            return;
                        }
                        default -> System.out.println("Choose a number from the menu.");
                    }
                } catch (IllegalArgumentException error) {
                    System.out.println(error.getMessage());
                } catch (SQLException error) {
                    printDatabaseError(choice, error);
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
                7. Add course
                8. List courses
                9. Update course
                10. Delete course
                11. Enroll student in a course
                12. Record or update grade
                13. Show student courses, grades, and GPA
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
        if (!confirm("Delete this student and all their enrollments and grades?")) {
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

    private void addCourse() throws SQLException {
        String code = prompt("Course code: ");
        String title = prompt("Course title: ");
        int credits = readNumber("Credits (1–6): ");
        courses.add(code, title, credits);
        System.out.println("Course added.");
    }

    private void listCourses() throws SQLException {
        List<Course> matches = courses.list();
        if (matches.isEmpty()) {
            System.out.println("No courses found.");
        }
        for (Course course : matches) {
            printCourse(course);
        }
    }

    private void updateCourse() throws SQLException {
        int id = readNumber("Course ID: ");
        var match = courses.findById(id);
        if (match.isEmpty()) {
            System.out.println("Course not found.");
            return;
        }
        Course course = match.get();
        printCourse(course);
        String code = prompt("New code (Enter to keep current): ");
        String title = prompt("New title (Enter to keep current): ");
        String credits = prompt("New credits (Enter to keep current): ");
        boolean updated = courses.update(id, code.isEmpty() ? course.code() : code,
                title.isEmpty() ? course.title() : title,
                credits.isEmpty() ? course.credits() : parseNumber(credits));
        System.out.println(updated ? "Course updated." : "Course not found.");
    }

    private void deleteCourse() throws SQLException {
        int id = readNumber("Course ID: ");
        var match = courses.findById(id);
        if (match.isEmpty()) {
            System.out.println("Course not found.");
            return;
        }
        printCourse(match.get());
        if (!confirm("Delete this course?")) {
            System.out.println("Deletion canceled.");
            return;
        }
        System.out.println(courses.delete(id) ? "Course deleted." : "Course not found.");
    }

    private void printCourse(Course course) {
        System.out.printf("%d | %s | %s | %d credit(s)%n",
                course.id(), course.code(), course.title(), course.credits());
    }

    private void enrollStudent() throws SQLException {
        int studentId = readNumber("Student ID: ");
        int courseId = readNumber("Course ID: ");
        enrollments.enroll(studentId, courseId);
        System.out.println("Student enrolled.");
    }

    private void saveGrade() throws SQLException {
        int studentId = readNumber("Student ID: ");
        int courseId = readNumber("Course ID: ");
        String letter = prompt("Grade (A, B, C, D, F): ");
        boolean saved = enrollments.saveGrade(studentId, courseId, letter);
        System.out.println(saved ? "Grade saved." : "No enrollment found for those IDs.");
    }

    private void showGpa() throws SQLException {
        int studentId = readNumber("Student ID: ");
        var student = students.findById(studentId);
        if (student.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        printStudent(student.get());
        var studentEnrollments = enrollments.listForStudent(studentId);

        if (studentEnrollments.isEmpty()) {
            System.out.println("No enrollments found.");
        }
        for (var enrollment : studentEnrollments) {
            Course course = enrollment.course();
            String grade = enrollment.grade() == null ? "Ungraded" : enrollment.grade().name();
            System.out.printf("%s | %s | %d credit(s) | %s%n",
                    course.code(), course.title(), course.credits(), grade);
        }

        var gpa = EnrollmentService.calculateGpa(studentEnrollments);
        if (gpa.isPresent()) {
            System.out.printf(Locale.ROOT, "GPA: %.2f / 4.00%n", gpa.getAsDouble());
        } else {
            System.out.println("GPA unavailable until a grade is recorded.");
        }
    }

    private boolean confirm(String question) {
        return prompt(question + " Type yes to confirm: ").equalsIgnoreCase("yes");
    }

    private int readNumber(String label) {
        return parseNumber(prompt(label));
    }

    private int parseNumber(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Enter a whole number in the supported range.");
        }
    }

    private String prompt(String label) {
        System.out.print(label);
        System.out.flush();
        return input.nextLine().strip();
    }

    private void printDatabaseError(String choice, SQLException error) {
        switch (error.getErrorCode()) {
            case 1062 -> {
                String message = switch (choice) {
                    case "1", "5" -> "A student already has that email.";
                    case "7", "9" -> "A course already has that code.";
                    case "11" -> "The student is already enrolled in that course.";
                    default -> "A record with that value already exists.";
                };
                System.out.println(message);
            }
            case 1217, 1451 -> System.out.println("This course has enrollments and cannot be deleted.");
            case 1216, 1452 -> System.out.println("Student or course ID not found. Check the IDs and try again.");
            default -> System.out.printf("Database operation failed (SQL state %s, error %d).%n",
                    error.getSQLState(), error.getErrorCode());
        }
    }
}
