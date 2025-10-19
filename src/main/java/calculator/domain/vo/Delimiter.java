package calculator.domain.vo;

import static calculator.domain.DelimiterConstants.CUSTOM_DELIMITER_START_INDEX;
import static calculator.domain.DelimiterConstants.CUSTOM_DELIMITER_SUFFIX;

public class Delimiter {
    private static final String DEFAULT_DELIMITER_PATTERN = "[,:]";
    private static final String COMMA = ",";
    private static final String COLON = ":";
    private static final int MINIMUM_CUSTOM_DELIMITER_LENGTH = 4;

    private final String pattern;

    private Delimiter(final String pattern) {
        this.pattern = pattern;
    }

    public static Delimiter of(final Expression expression) {
        if (expression.hasCustomDelimiter()) {
            return createCustomDelimiter(expression);
        }
        return createDefaultDelimiter();
    }

    private static Delimiter createDefaultDelimiter() {
        return new Delimiter(DEFAULT_DELIMITER_PATTERN);
    }

    private static Delimiter createCustomDelimiter(final Expression expression) {
        String normalizedValue = expression.getNormalizedValue();
        validateCustomDelimiterFormat(normalizedValue);

        int delimiterEndIndex = normalizedValue.indexOf(CUSTOM_DELIMITER_SUFFIX);
        String customDelimiter = normalizedValue.substring(CUSTOM_DELIMITER_START_INDEX, delimiterEndIndex);

        return new Delimiter("[" + customDelimiter + "]");
    }

    private static void validateCustomDelimiterFormat(final String value) {
        if (value.length() < MINIMUM_CUSTOM_DELIMITER_LENGTH) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
        }
        if (!value.contains(CUSTOM_DELIMITER_SUFFIX)) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
        }
        int delimiterEndIndex = value.indexOf(CUSTOM_DELIMITER_SUFFIX);
        if (delimiterEndIndex == CUSTOM_DELIMITER_START_INDEX) {
            throw new IllegalArgumentException("커스텀 구분자가 비어있습니다.");
        }
    }

    public String getPattern() {
        return pattern;
    }

    public void validateTextFormat(final String text) {
        if (isDefaultDelimiter()) {
            validateDefaultDelimiterFormat(text);
        }
    }

    private boolean isDefaultDelimiter() {
        return DEFAULT_DELIMITER_PATTERN.equals(pattern);
    }

    private void validateDefaultDelimiterFormat(final String text) {
        validateDelimiterAtEnd(text);
        validateConsecutiveDelimiters(text);
    }

    private void validateDelimiterAtEnd(final String text) {
        if (text.endsWith(COMMA) || text.endsWith(COLON)) {
            throw new IllegalArgumentException("구분자로 끝날 수 없습니다.");
        }
    }

    private void validateConsecutiveDelimiters(final String text) {
        if (text.contains(COMMA + COMMA) || text.contains(COLON + COLON)
                || text.contains(COMMA + COLON) || text.contains(COLON + COMMA)) {
            throw new IllegalArgumentException("연속된 구분자는 사용할 수 없습니다.");
        }
    }
}
