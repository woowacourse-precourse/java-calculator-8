package calculator;

public class Calculator {
    private static final int ZERO = 0;

    public int calculateSum(String[] numberStrings) {
        Number sum = Number.ZERO;
        for (String number : numberStrings) {
            if (isBlankOrNull(number)) {
                continue;
            }
            Number num = Number.of(number);
            sum = sum.add(num);
        }
        return sum.intValue();
    }

    private static boolean isBlankOrNull(String s) {
        return s == null || s.trim().isEmpty();
    }

    private static int parseIntOrThrow(String s) {
        return Number.of(s).intValue();
    }


    private static void validateNonNegative(int value) {
        if (value < ZERO) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
        }
    }
}
