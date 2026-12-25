package studentmanagement.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GradeTest {
    @Test
    void parsesLowercaseAndSurroundingSpace() {
        assertEquals(Grade.B, Grade.parse(" b "));
        assertEquals(3, Grade.B.points());
    }

    @Test
    void rejectsUnsupportedGrades() {
        assertThrows(IllegalArgumentException.class, () -> Grade.parse("A-"));
        assertThrows(IllegalArgumentException.class, () -> Grade.parse(""));
    }
}
