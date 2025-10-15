package calculator;

public class Parser {
    private static final String CHECK_CUSTOM_DELIMITER_REGEX = "^//.\\\\n.*";
    private static final String DELIMITER_REGEX_PREFIX = "[,|:|";
    private static final String DELIMITER_REGEX_SUFFIX = "]";

    public String[] parse(String input) {
        String DELIMITER_REGEX = DELIMITER_REGEX_PREFIX + DELIMITER_REGEX_SUFFIX;

        if (checkIsCustomDelimiter(input)) {
            char customDelimiter = input.charAt(2);

            validateIsNotNumber(customDelimiter);

            input = input.substring(5);
            DELIMITER_REGEX = combineCustomRegex(customDelimiter);
            return input.split(DELIMITER_REGEX);
        }

        return input.split(DELIMITER_REGEX);
    }

    private boolean checkIsCustomDelimiter(String input) {
        return input.matches(CHECK_CUSTOM_DELIMITER_REGEX);
    }

    private void validateIsNotNumber(char customDelimiter) {
        if (Character.isDigit(customDelimiter)) {
            throw new IllegalArgumentException("숫자는 커스텀 구분자가 될 수 없습니다.");
        }
    }

    private String combineCustomRegex(char customDelimiter) {
        return DELIMITER_REGEX_PREFIX + customDelimiter + DELIMITER_REGEX_SUFFIX;
    }
}
