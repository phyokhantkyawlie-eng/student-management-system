package studentmanagement.dao;

import studentmanagement.model.Course;
import studentmanagement.model.Enrollment;
import studentmanagement.model.Grade;
import studentmanagement.util.Database;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class EnrollmentDao {
    private final Database database;

    public EnrollmentDao(Database database) {
        this.database = database;
    }

    public void enroll(int studentId, int courseId) throws SQLException {
        String sql = "INSERT INTO enrollments (student_id, course_id) VALUES (?, ?)";
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            statement.setInt(2, courseId);
            statement.executeUpdate();
        }
    }

    public boolean saveGrade(int studentId, int courseId, Grade grade) throws SQLException {
        String sql = "UPDATE enrollments SET grade = ? WHERE student_id = ? AND course_id = ?";
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql)) {
            statement.setString(1, grade.name());
            statement.setInt(2, studentId);
            statement.setInt(3, courseId);
            return statement.executeUpdate() > 0;
        }
    }

    public List<Enrollment> findByStudentId(int studentId) throws SQLException {
        String sql = """
                SELECT c.id, c.code, c.title, c.credits, e.grade
                FROM enrollments e
                JOIN courses c ON c.id = e.course_id
                WHERE e.student_id = ?
                ORDER BY c.id
                """;
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            try (var rows = statement.executeQuery()) {
                List<Enrollment> enrollments = new ArrayList<>();
                while (rows.next()) {
                    var course = new Course(rows.getInt("id"), rows.getString("code"),
                            rows.getString("title"), rows.getInt("credits"));
                    String gradeLetter = rows.getString("grade");
                    Grade grade = gradeLetter == null ? null : Grade.valueOf(gradeLetter);
                    enrollments.add(new Enrollment(studentId, course, grade));
                }
                return enrollments;
            }
        }
    }
}
