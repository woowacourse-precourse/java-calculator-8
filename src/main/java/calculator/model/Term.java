package calculator.model;

public class Term {
    private final String ERROR_MESSAGE = "유효하지 않은 숫자 항입니다: ";
    private final String VALID_NUMBER_REGEX = "\\d+";
    private final int value;

    public Term(String value) {
        this.value = validate(value);
    }

    private int validate(String value) {
        if (value.isBlank()) {
            return 0;
        }
        validateNumberFormat(value);
        return Integer.parseInt(value);
    }

    private void validateNumberFormat(String value) {
        if (isInvalidNumberFormat(value)) {
            throw new IllegalArgumentException(ERROR_MESSAGE);
        }
    }

    private boolean isInvalidNumberFormat(String value) {
        return !value.matches(VALID_NUMBER_REGEX);
    }

    public int getValue() {
        return value;
    }
}