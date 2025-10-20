package calculator.model;

public class Validator {

    private static final String ERROR_INVALID_CHARACTER = "구분자가 아닌 문자가 포함되어 있습니다.";
    private static final String ERROR_NEGATIVE_NUMBER = "양수가 아닌 수는 허용되지 않습니다.";
    private static final String ERROR_NUMERIC_DELIMITER = "구분자는 숫자가 될 수 없습니다.";
    private static final String ERROR_INVALID_CUSTOM_DELIMITER_FORMAT = "커스텀 구분자 형식이 올바르지 않습니다.";

    public void validateTokens(String[] tokens) {
        for (String token : tokens) {
            if (!token.matches("-?\\d+")) {
                throw new IllegalArgumentException(ERROR_INVALID_CHARACTER);
            }
        }
    }

    public void validateNumber(int num) {
        if (num <= 0) {
            throw new IllegalArgumentException(ERROR_NEGATIVE_NUMBER);
        }
    }

    public void validateCustomDelimiter(String delimiter) {
        if (delimiter.matches("\\d+")) {
            throw new IllegalArgumentException(ERROR_NUMERIC_DELIMITER);
        }

    }

    public void validateCustomDelimiterFormat(int endIdx) {
        if (endIdx == -1) {
            throw new IllegalArgumentException(ERROR_INVALID_CUSTOM_DELIMITER_FORMAT);
        }
    }
}
