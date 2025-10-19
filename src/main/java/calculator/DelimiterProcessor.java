package calculator;

public class DelimiterProcessor {
    private static final String CUSTOM_PREFIX = "//";
    private static final String CUSTOM_SUFFIX = "\\n";
    private static final int CUSTOM_HEADER_LENGTH = 5;
    private static final int CUSTOM_DELIMITER_INDEX = 2;
    private static final char REPLACE_DELIMITER = ',';

    public String process(String input) {
        if (!hasCustomDelimiter(input)) {
            return input;
        }

        char customDelimiter = extractCustomDelimiter(input);
        Validator.validateNotBasicDelimiter(customDelimiter);

        String bodyString = removeCustomDelimiterHeader(input);
        return bodyString.replace(customDelimiter, REPLACE_DELIMITER);
    }

    private boolean hasCustomDelimiter(String input) {
        if (input.length() < CUSTOM_HEADER_LENGTH) {
            return false;
        }
        String header = input.substring(0, CUSTOM_HEADER_LENGTH);
        return header.startsWith(CUSTOM_PREFIX) && header.endsWith(CUSTOM_SUFFIX);
    }

    private char extractCustomDelimiter(String input) {
        return input.charAt(CUSTOM_DELIMITER_INDEX);
    }

    private String removeCustomDelimiterHeader(String input) {
        return input.substring(CUSTOM_HEADER_LENGTH);
    }
}
