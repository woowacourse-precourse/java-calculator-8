package calculator;

public class InputParser {
    private static final String DEFAULT_DELIMITER_PATTERN = ",|:";
    private static final String CUSTOM_HEADER_PREFIX = "//";
    private static final String CUSTOM_HEADER_POSTFIX = "\\n";

    public String[] parse(String input) {
        if (input == null) input = "";

        String delimiterPattern = extractDelimiterPattern(input);
        String numbers = extractNumbersPart(input);

        return numbers.split(delimiterPattern);
    }

    private String extractDelimiterPattern(String input) {
        if (hasNoCustomHeader(input)) {
            return DEFAULT_DELIMITER_PATTERN;
        }

        int startIndex = CUSTOM_HEADER_PREFIX.length();
        int endIndex = input.indexOf(CUSTOM_HEADER_POSTFIX, startIndex);

        String customDelimiter = input.substring(startIndex, endIndex);
        return DEFAULT_DELIMITER_PATTERN + "|" + customDelimiter;
    }

    private String extractNumbersPart(String input) {
        if (hasNoCustomHeader(input)) {
            return input;
        }

        int endIndex = input.indexOf(CUSTOM_HEADER_POSTFIX) + CUSTOM_HEADER_POSTFIX.length();
        return input.substring(endIndex);
    }

    private boolean hasNoCustomHeader(String input) {
        return !input.startsWith(CUSTOM_HEADER_PREFIX);
    }
}


