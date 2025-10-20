package calculator.model;

public class CalculatorValue {
    private static final String CUSTOM_SEPARATOR_PREFIX = "//";
    private static final String CUSTOM_SEPARATOR_SUFFIX = "\\n";

    private final String value;

    private CalculatorValue(String value) {
        this.value = value;
    }

    public static CalculatorValue from(String value) {
        return new CalculatorValue(value);
    }

    public String getCustomSeparatorPart() {
        if (!hasCustomSeparatorPart()) {
            return "";
        }
        int beginIndex = value.indexOf(CUSTOM_SEPARATOR_PREFIX) + CUSTOM_SEPARATOR_PREFIX.length();
        int endIndex = value.indexOf(CUSTOM_SEPARATOR_SUFFIX);
        return value.substring(beginIndex, endIndex);
    }

    public String getNumberPart() {
        if (!hasCustomSeparatorPart()) {
            return value;
        }
        int beginIndex = value.indexOf(CUSTOM_SEPARATOR_SUFFIX) + CUSTOM_SEPARATOR_SUFFIX.length();
        return value.substring(beginIndex);
    }

    public boolean hasCustomSeparatorPart() {
        return value.startsWith(CUSTOM_SEPARATOR_PREFIX) &&
                value.contains(CUSTOM_SEPARATOR_SUFFIX);
    }

}
