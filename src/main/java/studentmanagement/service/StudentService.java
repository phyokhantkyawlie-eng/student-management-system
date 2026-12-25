package studentmanagement.service;

import studentmanagement.dao.StudentDao;
import studentmanagement.model.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public final class StudentService {
    private final StudentDao students;

    public StudentService(StudentDao students) {
        this.students = students;
    }

    public void add(String name, String email) throws SQLException {
        students.add(Validation.requiredText(name, "Name", 100), validateEmail(email));
    }

    public List<Student> list() throws SQLException {
        return students.findAll();
    }

    public Optional<Student> findById(int id) throws SQLException {
        return students.findById(Validation.positiveId(id));
    }

    public List<Student> findByName(String name) throws SQLException {
        return students.findByName(Validation.requiredText(name, "Search name", 100));
    }

    public boolean update(int id, String name, String email) throws SQLException {
        return students.update(Validation.positiveId(id),
                Validation.requiredText(name, "Name", 100), validateEmail(email));
    }

    public boolean delete(int id) throws SQLException {
        return students.delete(Validation.positiveId(id));
    }

    static String validateEmail(String input) {
        String email = Validation.requiredText(input, "Email", 150);
        if (!email.matches("[^\\s@]+@[^\\s@.]+(?:\\.[^\\s@.]+)+")) {
            throw new IllegalArgumentException("Enter an email like student@example.com.");
        }
        return email;
    }
}
