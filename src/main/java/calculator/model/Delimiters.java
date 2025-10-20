package calculator.model;

import java.util.regex.Pattern;

public record Delimiters(String customizeDelimiters) {
    private static final String DEFAULT_DELIMITER_COMMA = ",";
    private static final String DEFAULT_DELIMITER_COLON = ":";
    private static final String DEFAULT_DELIMITER = DEFAULT_DELIMITER_COLON + "|" + DEFAULT_DELIMITER_COMMA;

    public Delimiters {
        validate(customizeDelimiters);
    }

    public static Delimiters of(final String customizeDelimiters) {
        return new Delimiters(Pattern.quote(customizeDelimiters));
    }

    public String getDelimiters() {
        return DEFAULT_DELIMITER + "|" + customizeDelimiters;
    }

    private void validate(String customizeDelimiters) {
        if (customizeDelimiters.contains(DEFAULT_DELIMITER_COMMA) | customizeDelimiters.contains(
                DEFAULT_DELIMITER_COLON)) {
            throw new IllegalArgumentException("커스텀 구분자는 기본 구분자를 포함할 수 없습니다");
        }
    }
}
