package calculator;

import java.util.regex.Pattern;

public class Delimiter {
    private static final String DEFAULT_PATTERN = ",|:";
    private static final String CUSTOM_PREFIX = "//";

    private final String pattern;

    private Delimiter(String pattern) {
        this.pattern = pattern;
    }

    public static Delimiter defaultDelimiter() {
        return new Delimiter(DEFAULT_PATTERN);
    }

    public static boolean hasCustomDelimiter(String text) {
        return text.startsWith(CUSTOM_PREFIX);
    }

    public static Delimiter custom(String value) {
        if (value.isEmpty()) {
            throw new IllegalArgumentException("custom delimiter must not be empty");
        }
        return new Delimiter(Pattern.quote(value));
    }

    public String pattern() {
        return pattern;
    }
}
