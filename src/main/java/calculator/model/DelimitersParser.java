package calculator.model;

import calculator.domain.Delimiters;

public class DelimitersParser {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";

    public Delimiters parse(String input) {
        if (input == null || !input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return new Delimiters();
        }

        int delimiterEndIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        if (delimiterEndIndex == -1) {
            return new Delimiters();
        }

        String customDelimiter = input.substring(CUSTOM_DELIMITER_PREFIX.length(), delimiterEndIndex);
        return new Delimiters(customDelimiter);
    }
}
