package calculator.util;

public class DelimiterUtil {
    private static final String DEFAULT_DELIMITERS = ",|:";
    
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
}
