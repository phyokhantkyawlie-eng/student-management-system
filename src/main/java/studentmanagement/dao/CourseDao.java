package studentmanagement.dao;

import studentmanagement.model.Course;
import studentmanagement.util.Database;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class CourseDao {
    private final Database database;

    public CourseDao(Database database) {
        this.database = database;
    }

    public void add(String code, String title, int credits) throws SQLException {
        String sql = "INSERT INTO courses (code, title, credits) VALUES (?, ?, ?)";
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql)) {
            statement.setString(1, code);
            statement.setString(2, title);
            statement.setInt(3, credits);
            statement.executeUpdate();
        }
    }

    public List<Course> findAll() throws SQLException {
        String sql = "SELECT id, code, title, credits FROM courses ORDER BY id";
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql);
             var rows = statement.executeQuery()) {
            List<Course> courses = new ArrayList<>();
            while (rows.next()) {
                courses.add(readCourse(rows));
            }
            return courses;
        }
    }

    public Optional<Course> findById(int id) throws SQLException {
        String sql = "SELECT id, code, title, credits FROM courses WHERE id = ?";
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (var rows = statement.executeQuery()) {
                return rows.next() ? Optional.of(readCourse(rows)) : Optional.empty();
            }
        }
    }

    public boolean update(int id, String code, String title, int credits) throws SQLException {
        String sql = "UPDATE courses SET code = ?, title = ?, credits = ? WHERE id = ?";
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql)) {
            statement.setString(1, code);
            statement.setString(2, title);
            statement.setInt(3, credits);
            statement.setInt(4, id);
            return statement.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM courses WHERE id = ?";
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        }
    }

    private Course readCourse(ResultSet row) throws SQLException {
        return new Course(row.getInt("id"), row.getString("code"),
                row.getString("title"), row.getInt("credits"));
    }
}
