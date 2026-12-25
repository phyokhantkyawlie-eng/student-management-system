package studentmanagement.service;

import org.junit.jupiter.api.Test;
import studentmanagement.model.Course;
import studentmanagement.model.Enrollment;
import studentmanagement.model.Grade;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EnrollmentServiceTest {
    private final Course programming = new Course(1, "CS101", "Programming", 4);
    private final Course algorithms = new Course(2, "CS205", "Algorithms", 3);
    private final Course writing = new Course(3, "ENG110", "Writing", 2);

    @Test
    void weightsGradesByCreditAndSkipsUngradedCourses() {
        var enrollments = List.of(new Enrollment(1, programming, Grade.A),
                new Enrollment(1, algorithms, Grade.B), new Enrollment(1, writing, null));

        var gpa = EnrollmentService.calculateGpa(enrollments);

        assertEquals(25.0 / 7, gpa.orElseThrow(), 0.0001);
    }

    @Test
    void includesFailingGradesInTotalCredits() {
        var enrollments = List.of(new Enrollment(1, programming, Grade.A),
                new Enrollment(1, algorithms, Grade.F));

        assertEquals(16.0 / 7, EnrollmentService.calculateGpa(enrollments).orElseThrow(), 0.0001);
    }

    @Test
    void distinguishesZeroGpaFromMissingGpa() {
        var failing = List.of(new Enrollment(1, programming, Grade.F));
        var ungraded = List.of(new Enrollment(1, programming, null));

        assertEquals(0.0, EnrollmentService.calculateGpa(failing).orElseThrow(), 0.0001);
        assertTrue(EnrollmentService.calculateGpa(ungraded).isEmpty());
        assertTrue(EnrollmentService.calculateGpa(List.of()).isEmpty());
    }
}
