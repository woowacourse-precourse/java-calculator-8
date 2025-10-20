package calculator;

public class PositiveNumber {
    private final int value;

    private PositiveNumber(int value) {
        this.value = value;
    }

    public static PositiveNumber from(String text) {
        if (text == null) {
            throw new IllegalArgumentException("number text must not be null");
        }

        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("number text must not be blank");
        }

        int number = parse(trimmed);
        if (number < 0) {
            throw new IllegalArgumentException("number must be positive");
        }

        return new PositiveNumber(number);
    }

    private static int parse(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("number must be an integer", exception);
        }
    }

    public int toInt() {
        return value;
    }
}
