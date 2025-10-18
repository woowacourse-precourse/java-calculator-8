package calculator;

public class Calculator {
    private static final int ZERO = 0;

    public int calculateSum(String[] numberStrings) {
        int sum = ZERO;
        for (String number : numberStrings) {
            if (isBlankOrNull(number)) {
                continue;
            }
            String trimmedNumber = number.trim();

            final int value = parseIntOrThrow(trimmedNumber);

            validateNonNegative(value);

            sum += value;
        }
        return sum;
    }

    private static boolean isBlankOrNull(String s) {
        return s == null || s.trim().isEmpty();
    }

    private static int parseIntOrThrow(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: '" + s + "'");
        }
    }

    private static void validateNonNegative(int value) {
        if (value < ZERO) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
        }
    }
}
