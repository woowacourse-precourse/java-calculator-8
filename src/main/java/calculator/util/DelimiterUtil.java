package calculator.util;

public class DelimiterUtil {
    private static final String DEFAULT_DELIMITERS = ",|:";

    private void validateDelimiterRegisterForm(String input) {
        if ((input.startsWith("//") && !input.contains("\\n")) || (!input.startsWith("//") && input.contains("\\n"))) {
            throw new IllegalArgumentException();
        }
    }
}
