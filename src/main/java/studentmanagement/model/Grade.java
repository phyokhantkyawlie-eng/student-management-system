package studentmanagement.model;

import java.util.Locale;

public enum Grade {
    A(4), B(3), C(2), D(1), F(0);

    private final int points;

    Grade(int points) {
        this.points = points;
    }

    public int points() {
        return points;
    }

    public static Grade parse(String input) {
        try {
            return Grade.valueOf(input.strip().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException error) {
            throw new IllegalArgumentException("Enter A, B, C, D, or F.");
        }
    }
}
