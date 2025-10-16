package calculator.domain;


public class Expression {

    public static final String ZERO = "0";
    private final String userString;
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SEPARATOR = "\\n";

    private Expression(String userString) {
        this.userString = userString;
    }

    public static Expression of(String input) {
        if (input == null || input.isBlank()) {
            return new Expression(ZERO);
        }
        return new Expression(input);
    }

    public boolean hasCustomDelimiter() {
        return userString.startsWith(CUSTOM_DELIMITER_PREFIX) && userString.contains(
                CUSTOM_DELIMITER_SEPARATOR);
    }

    public String extractCustomDelimiter() {
        if (!hasCustomDelimiter()) {
            throw new IllegalArgumentException();
        }

        int separatorIndex = userString.indexOf(CUSTOM_DELIMITER_SEPARATOR);
        return userString.substring(CUSTOM_DELIMITER_PREFIX.length(), separatorIndex);
    }

    public String getNumberString() {
        if (!hasCustomDelimiter()) {
            return userString;
        }
        int separatorIndex = userString.indexOf(CUSTOM_DELIMITER_SEPARATOR);
        return userString.substring(separatorIndex + CUSTOM_DELIMITER_SEPARATOR.length());
    }
}
