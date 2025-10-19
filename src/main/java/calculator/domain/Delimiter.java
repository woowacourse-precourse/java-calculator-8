package calculator.domain;

public class Delimiter {
    private static final String DEFAULT_DELIMITER_PATTERN = "[,:]";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\n";
    private static final int CUSTOM_DELIMITER_START_INDEX = 2;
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
        String value = expression.getValue();
        String normalizedValue = normalizeNewline(value);
        validateCustomDelimiterFormat(normalizedValue);

        int delimiterEndIndex = normalizedValue.indexOf(CUSTOM_DELIMITER_SUFFIX);
        String customDelimiter = normalizedValue.substring(CUSTOM_DELIMITER_START_INDEX, delimiterEndIndex);

        return new Delimiter("[" + customDelimiter + "]");
    }

    private static String normalizeNewline(final String value) {
        return value.replace("\\n", "\n");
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
}
