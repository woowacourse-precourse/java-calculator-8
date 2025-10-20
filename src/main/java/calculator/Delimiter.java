package calculator;

import java.util.regex.Pattern;

public class Delimiter {
    private static final String DEFAULT_DELIMITERS = ",:";
    private final String customDelimiter;

    public Delimiter(String customDelimiter) {
        this.customDelimiter = customDelimiter;
    }

    public Delimiter() {
        this.customDelimiter = "";
    }

    public String getDelimiters() {
        String quoteCustomDelimiter = Pattern.quote(customDelimiter);
        return DEFAULT_DELIMITERS + quoteCustomDelimiter;
    }

    public String getCustomDelimiter() {
        return customDelimiter;
    }

    public boolean hasCustomDelimiter() {
        return !customDelimiter.isEmpty();
    }

}
