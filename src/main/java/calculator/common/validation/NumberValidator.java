package calculator.common.validation;

public final class NumberValidator {

    private NumberValidator() {}

    public static int parseStrictPositive(String token) {
        try {
            int v = Integer.parseInt(token);
            if (v <= 0) {
                throw new IllegalArgumentException("양수만 허용됩니다: " + v);
            }
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
        }
    }
}