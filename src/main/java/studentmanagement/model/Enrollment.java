package studentmanagement.model;

// A null grade means the student is enrolled and waiting for a grade.
public record Enrollment(int studentId, Course course, Grade grade) {
}
