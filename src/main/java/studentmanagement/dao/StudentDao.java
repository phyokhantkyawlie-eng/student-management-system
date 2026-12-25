package studentmanagement.dao;

import studentmanagement.model.Student;
import studentmanagement.util.Database;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class StudentDao {
    private final Database database;

    public StudentDao(Database database) {
        this.database = database;
    }

    public void add(String name, String email) throws SQLException {
        String sql = "INSERT INTO students (name, email) VALUES (?, ?)";
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setString(2, email);
            statement.executeUpdate();
        }
    }

    public List<Student> findAll() throws SQLException {
        String sql = "SELECT id, name, email FROM students ORDER BY id";
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql);
             var rows = statement.executeQuery()) {
            return readStudents(rows);
        }
    }

    public Optional<Student> findById(int id) throws SQLException {
        String sql = "SELECT id, name, email FROM students WHERE id = ?";
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (var rows = statement.executeQuery()) {
                return rows.next() ? Optional.of(readStudent(rows)) : Optional.empty();
            }
        }
    }

    public List<Student> findByName(String name) throws SQLException {
        // LOCATE treats percent signs and underscores as ordinary characters.
        String sql = "SELECT id, name, email FROM students WHERE LOCATE(?, name) > 0 ORDER BY id";
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            try (var rows = statement.executeQuery()) {
                return readStudents(rows);
            }
        }
    }

    public boolean update(int id, String name, String email) throws SQLException {
        String sql = "UPDATE students SET name = ?, email = ? WHERE id = ?";
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setString(2, email);
            statement.setInt(3, id);
            return statement.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (var connection = database.connect();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        }
    }

    private List<Student> readStudents(ResultSet rows) throws SQLException {
        List<Student> students = new ArrayList<>();
        while (rows.next()) {
            students.add(readStudent(rows));
        }
        return students;
    }

    private Student readStudent(ResultSet row) throws SQLException {
        return new Student(row.getInt("id"), row.getString("name"), row.getString("email"));
    }
}
