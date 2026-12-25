package studentmanagement.service;

import studentmanagement.dao.EnrollmentDao;
import studentmanagement.model.Enrollment;
import studentmanagement.model.Grade;

import java.sql.SQLException;
import java.util.List;
import java.util.OptionalDouble;

public final class EnrollmentService {
    private final EnrollmentDao enrollments;

    public EnrollmentService(EnrollmentDao enrollments) {
        this.enrollments = enrollments;
    }

    public void enroll(int studentId, int courseId) throws SQLException {
        enrollments.enroll(Validation.positiveId(studentId), Validation.positiveId(courseId));
    }

    public boolean saveGrade(int studentId, int courseId, String letter) throws SQLException {
        return enrollments.saveGrade(Validation.positiveId(studentId),
                Validation.positiveId(courseId), Grade.parse(letter));
    }

    public List<Enrollment> listForStudent(int studentId) throws SQLException {
        return enrollments.findByStudentId(Validation.positiveId(studentId));
    }

    public static OptionalDouble calculateGpa(List<Enrollment> studentEnrollments) {
        double totalGradePoints = 0;
        int totalGradedCredits = 0;

        for (Enrollment enrollment : studentEnrollments) {
            if (enrollment.grade() != null) {
                int credits = enrollment.course().credits();
                totalGradePoints += enrollment.grade().points() * credits;
                totalGradedCredits += credits;
            }
        }

        if (totalGradedCredits == 0) {
            return OptionalDouble.empty();
        }
        return OptionalDouble.of(totalGradePoints / totalGradedCredits);
    }
}
