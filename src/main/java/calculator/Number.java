package calculator;

public class Number {
    static final Number ZERO = new Number(0);

    private final int value;
    private static final int ZERO_INT = 0;

    private Number(int value) {
        this.value = value;
    }

    int intValue() {
        return value;
    }

    private static void validateNonNegative(int value) {
        if (value < ZERO_INT) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
        }
    }
}
