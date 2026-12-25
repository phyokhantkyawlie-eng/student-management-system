package studentmanagement.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidationTest {
    @Test
    void trimsTextAndRejectsBlankOrOversizedText() {
        assertEquals("Ada", Validation.requiredText("  Ada ", "Name", 3));
        assertThrows(IllegalArgumentException.class, () -> Validation.requiredText(" ", "Name", 100));
        assertThrows(IllegalArgumentException.class, () -> Validation.requiredText("Ada", "Name", 2));
    }

    @Test
    void rejectsNonPositiveIds() {
        assertEquals(1, Validation.positiveId(1));
        assertThrows(IllegalArgumentException.class, () -> Validation.positiveId(0));
        assertThrows(IllegalArgumentException.class, () -> Validation.positiveId(-1));
    }

    @Test
    void checksEmailFormat() {
        assertEquals("student@example.com", StudentService.validateEmail(" student@example.com "));
        assertThrows(IllegalArgumentException.class, () -> StudentService.validateEmail("student.example.com"));
        assertThrows(IllegalArgumentException.class, () -> StudentService.validateEmail("a b@example.com"));
    }

    @Test
    void normalizesAndValidatesCourseCodes() {
        assertEquals("CS-101", CourseService.normalizeCode(" cs-101 "));
        assertThrows(IllegalArgumentException.class, () -> CourseService.normalizeCode("CS 101"));
    }

    @Test
    void acceptsOnlyCreditsWithinTheRange() {
        assertEquals(1, CourseService.validateCredits(1));
        assertEquals(6, CourseService.validateCredits(6));
        assertThrows(IllegalArgumentException.class, () -> CourseService.validateCredits(0));
        assertThrows(IllegalArgumentException.class, () -> CourseService.validateCredits(7));
    }
}
