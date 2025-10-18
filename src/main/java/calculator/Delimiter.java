package calculator;

public class Delimiter {
    private static final String BASE_DELIMITER = ",:";
    private static final String REGEX_OPEN_BRACKET = "[";
    private static final String REGEX_CLOSE_BRACKET = "]";
    private static final String DEFAULT_DELIMITERS = ",:";
    private final String customDelimiter;

    public Delimiter(String customDelimiter) {
        this.customDelimiter = customDelimiter;
    }

    public Delimiter() {
        this.customDelimiter = "";
    }

    public String getDelimiters() {
        return DEFAULT_DELIMITERS + customDelimiter;
    }

    public String getCustomDelimiter() {
        return customDelimiter;
    }

    public boolean hasCustomDelimiter() {
        return !customDelimiter.isEmpty();
    }

}
