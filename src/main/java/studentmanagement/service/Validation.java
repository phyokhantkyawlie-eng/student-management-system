package studentmanagement.service;

final class Validation {
    private Validation() {
    }

    static int positiveId(int id) {
        if (id < 1) {
            throw new IllegalArgumentException("Use a positive ID.");
        }
        return id;
    }

    static String requiredText(String input, String label, int maxLength) {
        String text = input.strip();
        if (text.isEmpty() || text.codePointCount(0, text.length()) > maxLength) {
            throw new IllegalArgumentException(
                    label + " must contain 1 to " + maxLength + " characters.");
        }
        return text;
    }
}
