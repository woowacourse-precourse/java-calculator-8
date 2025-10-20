package calculator.domain;

public class NumberValidator {

    public static final String INVALID_NUMBER_FORMAT = "유효하지 않은 형식입니다.";
    public static final String NEGATIVE_NUMBER_NOT_ALLOWED = "음수는 입력할 수 없습니다.";

    public int validate(String numStr) {
        int num = parseNumber(numStr);
        validateNegative(num);
        return num;
    }

    private int parseNumber(String numStr) {
        try {
            return Integer.parseInt(numStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_NUMBER_FORMAT);
        }
    }

    private void validateNegative(int num) {
        if (num < 0) {
            throw new IllegalArgumentException(NEGATIVE_NUMBER_NOT_ALLOWED);
        }
    }

}
