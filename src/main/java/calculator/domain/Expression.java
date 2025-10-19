package calculator.domain;

public class Expression {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\n";

    private final String value;

    public Expression(final String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public String getNormalizedValue() {
        return value.replace("\\n", "\n");
    }

    public boolean isEmpty() {
        return value.isEmpty();
    }

    public boolean hasCustomDelimiter() {
        return value.startsWith(CUSTOM_DELIMITER_PREFIX);
    }
}
