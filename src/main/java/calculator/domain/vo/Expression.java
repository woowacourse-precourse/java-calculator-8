package calculator.domain.vo;

import static calculator.domain.DelimiterConstants.CUSTOM_DELIMITER_PREFIX;

public class Expression {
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
