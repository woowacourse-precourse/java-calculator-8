package calculator.util;

public class DelimiterUtil {
    private static final String DEFAULT_DELIMITERS = ",|:";

    public String getInputDelimiterRegex(String input) {
        validateDelimiterRegisterForm(input);
        String customDelimiter = null;
        if (input.startsWith("//") && input.contains("\\n")) {
            customDelimiter = input.substring(2, input.indexOf("\\n"));
            validateCustomDelimiter(customDelimiter);
        }
        return getDelimiterRegex(customDelimiter);
    }

    private String getDelimiterRegex(String customDelimiter) {
        if (customDelimiter == null) {
            return DEFAULT_DELIMITERS;
        } else {
            return customDelimiter + "|" + DEFAULT_DELIMITERS;
        }
    }

    private void validateCustomDelimiter(String customDelimiter) {
        if (customDelimiter.length() != 1) {
            throw new IllegalArgumentException();
        }
    }

    private void validateDelimiterRegisterForm(String input) {
        if ((input.startsWith("//") && !input.contains("\\n")) || (!input.startsWith("//") && input.contains("\\n"))) {
            throw new IllegalArgumentException();
        }
    }

    public String getDelimiterRegistrationRemovedInput(String input) {
        validateDelimiterRegisterForm(input);
        if (input.startsWith("//") && input.contains("\\n")) {
            int beginIndex = input.indexOf("\\n") + "\\n".length();
            return input.substring(beginIndex);
        }
        return input;
    }
}
