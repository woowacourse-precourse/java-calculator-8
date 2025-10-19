package calculator;

public class Number {
    static final Number ZERO = new Number(0);

    private final int value;
    private static final int ZERO_INT = 0;

    private Number(int value) {
        this.value = value;
    }

    static Number of(String raw) {
        if (isBlankOrNull(raw)) {
            throw new IllegalArgumentException("빈 문자열은 숫자로 변환할 수 없습니다.");
        }
        int v = parseIntOrThrow(raw);
        return new Number(v);
    }

    int intValue() {
        return value;
    }

    Number add(Number other) {
        if (other == null) {
            throw new IllegalArgumentException("더할 값이 null입니다.");
        }
        return new Number(this.value + other.value);
    }

    private static void validateNonNegative(int value) {
        if (value < ZERO_INT) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
        }
    }

    private static int parseIntOrThrow(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: '" + s + "'");
        }
    }

    private static boolean isBlankOrNull(String s) {
        return s == null || s.trim().isEmpty();
    }
}
