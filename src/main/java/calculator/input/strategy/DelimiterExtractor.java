package calculator.input.strategy;

import calculator.parsing.InputRecord;
import calculator.parsing.ParseContext;
import calculator.parsing.RegexFactory;

public class DelimiterExtractor implements DelimiterStrategy {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String DELIMITER = "\\n";

    public boolean hasCustomDelimiter(String input) {
        return input.startsWith(CUSTOM_DELIMITER_PREFIX) && input.contains(DELIMITER);
    }

    public ParseContext parse(String input) {
        int delimiterEnd = input.indexOf(DELIMITER);

        String customDelimiter = extractDelimiter(input, delimiterEnd);
        String numbers = extractNumbers(input, delimiterEnd);

        return new ParseContext(
                new InputRecord(numbers),
                RegexFactory.getCustomRegex(customDelimiter)
        );
    }

    private String extractDelimiter(String input, int delimiterEnd) {
        return input.substring(CUSTOM_DELIMITER_PREFIX.length(), delimiterEnd);
    }

    private String extractNumbers(String input, int delimiterEnd) {
        return input.substring(delimiterEnd + DELIMITER.length());
    }
}
