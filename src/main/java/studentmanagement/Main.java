package studentmanagement;

import studentmanagement.dao.CourseDao;
import studentmanagement.dao.EnrollmentDao;
import studentmanagement.dao.StudentDao;
import studentmanagement.service.CourseService;
import studentmanagement.service.EnrollmentService;
import studentmanagement.service.StudentService;
import studentmanagement.ui.ConsoleMenu;
import studentmanagement.util.Database;

import java.sql.SQLException;
import java.util.Scanner;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        Database database;
        try {
            database = Database.fromEnvironment();
            // Test the configuration before asking the user to enter any data.
            try (var connection = database.connect()) {
                System.out.println("Connected to the database.");
            }
        } catch (IllegalArgumentException error) {
            System.err.println(error.getMessage());
            return;
        } catch (SQLException error) {
            System.err.printf("Could not connect to MySQL (SQL state %s, error %d).%n",
                    error.getSQLState(), error.getErrorCode());
            System.err.println("Check that MySQL is running, the schema is initialized, and the DB settings are correct.");
            return;
        }

        var students = new StudentService(new StudentDao(database));
        var courses = new CourseService(new CourseDao(database));
        var enrollments = new EnrollmentService(new EnrollmentDao(database));
        try (var input = new Scanner(System.in)) {
            new ConsoleMenu(input, students, courses, enrollments).run();
        }
    }
}
