package studentmanagement.service;

import studentmanagement.dao.CourseDao;
import studentmanagement.model.Course;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public final class CourseService {
    private final CourseDao courses;

    public CourseService(CourseDao courses) {
        this.courses = courses;
    }

    public void add(String code, String title, int credits) throws SQLException {
        courses.add(normalizeCode(code), Validation.requiredText(title, "Title", 100),
                validateCredits(credits));
    }

    public List<Course> list() throws SQLException {
        return courses.findAll();
    }

    public Optional<Course> findById(int id) throws SQLException {
        return courses.findById(Validation.positiveId(id));
    }

    public boolean update(int id, String code, String title, int credits) throws SQLException {
        return courses.update(Validation.positiveId(id), normalizeCode(code),
                Validation.requiredText(title, "Title", 100), validateCredits(credits));
    }

    public boolean delete(int id) throws SQLException {
        return courses.delete(Validation.positiveId(id));
    }

    static String normalizeCode(String input) {
        String code = input.strip().toUpperCase(Locale.ROOT);
        if (!code.matches("[A-Z0-9][A-Z0-9-]{0,19}")) {
            throw new IllegalArgumentException(
                    "Use 1 to 20 letters, digits, or hyphens for the course code. Start with a letter or digit.");
        }
        return code;
    }

    static int validateCredits(int credits) {
        if (credits < 1 || credits > 6) {
            throw new IllegalArgumentException("Credits must be between 1 and 6.");
        }
        return credits;
    }
}
