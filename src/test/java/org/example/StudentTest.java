package org.example;

import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StudentTest {
    @Test
    void readsAndUpdatesEachField() {
        Student student = new Student(101, "  Phyo  ", 0.0);

        assertEquals(101, student.getId());
        assertEquals("Phyo", student.getName());
        assertEquals(0.0, student.getGpa());

        student.setId(104);
        student.setName("  Phyo Kyaw  ");
        student.setGpa(4.0);

        assertEquals(104, student.getId());
        assertEquals("Phyo Kyaw", student.getName());
        assertEquals(4.0, student.getGpa());
        assertEquals("Student{id=104, name='Phyo Kyaw', gpa=4.0}", student.toString());
    }

    @Test
    void rejectsInvalidConstructorArguments() {
        assertThrows(IllegalArgumentException.class, () -> new Student(0, "Phyo", 3.65));
        assertThrows(IllegalArgumentException.class, () -> new Student(101, null, 3.65));
        assertThrows(IllegalArgumentException.class, () -> new Student(101, " \t", 3.65));
        assertThrows(IllegalArgumentException.class, () -> new Student(101, "Phyo", -0.1));
        assertThrows(IllegalArgumentException.class, () -> new Student(101, "Phyo", 4.1));
        assertThrows(IllegalArgumentException.class, () -> new Student(101, "Phyo", Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new Student(101, "Phyo", Double.POSITIVE_INFINITY));
    }

    @Test
    void rejectedUpdatesPreserveExistingValues() {
        Student student = new Student(101, "Phyo", 3.65);

        assertThrows(IllegalArgumentException.class, () -> student.setId(-1));
        assertThrows(IllegalArgumentException.class, () -> student.setName(""));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.1));
        assertEquals(101, student.getId());
        assertEquals("Phyo", student.getName());
        assertEquals(3.65, student.getGpa());
    }

    @Test
    void usesIdForEqualityAndHashCode() {
        Student original = new Student(101, "Phyo", 3.65);
        Student sameId = new Student(101, "Phyo Kyaw", 3.80);
        Student differentId = new Student(102, "Phyo", 3.65);

        assertEquals(original, sameId);
        assertEquals(sameId, original);
        assertEquals(original.hashCode(), sameId.hashCode());
        assertNotEquals(original, differentId);
        assertNotEquals(original, null);
        assertNotEquals(original, "Phyo");

        HashMap<Integer, Student> students = new HashMap<>();
        students.put(original.getId(), original);
        assertEquals(sameId, students.get(sameId.getId()));
    }
}
