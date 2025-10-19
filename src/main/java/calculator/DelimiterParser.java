package calculator;

import java.util.regex.Pattern;

public class DelimiterParser {

    private static final String DEFAULT_DELIMITERS = ",|:";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";

    public ParsedInput parse(String input, String customDelimiter) {
        String delimiters = DEFAULT_DELIMITERS;
        String numbersText = input;

        if (!customDelimiter.isEmpty()) {
            String escaped = Pattern.quote(customDelimiter);
            delimiters += "|" + escaped;

            int suffixIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
            int numbersStartIndex = suffixIndex + CUSTOM_DELIMITER_SUFFIX.length();
            numbersText = input.substring(numbersStartIndex);
        }

        return new ParsedInput(delimiters, numbersText);
    }

    public record ParsedInput(String delimiter, String numbersText) {
    }
}
