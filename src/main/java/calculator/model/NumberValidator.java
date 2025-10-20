package calculator.model;

public class NumberValidator {
    private static final int MINIMUM_VALUE = 0;

    public int parseAndValidate(String number) {
        int parsedNumber = parseNumber(number);
        validateNonNegative(parsedNumber);
        return parsedNumber;
    }

    private int parseNumber(String number) {
        try {
            String trimmed = number.trim();

            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("빈 문자열은 숫자로 변환할 수 없습니다.");
            }

            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 형식이 올바르지 않습니다: " + number);
        }
    }

    private void validateNonNegative(int number) {
        if (number < MINIMUM_VALUE) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
        }
    }
}