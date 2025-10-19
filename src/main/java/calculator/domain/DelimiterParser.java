package calculator.domain;

import calculator.exception.ErrorMessage;

import java.util.regex.Pattern;

public class DelimiterParser {

    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\n";
    private static final String BASIC_DELIMITERS = "[,:]";

    public String[] parse(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_INPUT);
        }
        if (!input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return input.split(BASIC_DELIMITERS);
        }
        return parseWithCustomDelimiter(input);
    }

    private String[] parseWithCustomDelimiter(String input) {
        int delimiterEndIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);

        if (delimiterEndIndex == -1) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_CUSTOM_FORMAT);
        }

        String customDelimiter = extractDelimiter(input, delimiterEndIndex);
        validateDelimiter(customDelimiter);

        String numbersString = input.substring(delimiterEndIndex + 1);
        return numbersString.split(Pattern.quote(customDelimiter));
    }

    private String extractDelimiter(String input, int delimiterEndIndex) {
        return input.substring(CUSTOM_DELIMITER_PREFIX.length(), delimiterEndIndex);
    }

    private void validateDelimiter(String delimiter) {
        if (delimiter.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_DELIMITER);
        }
    }
}
