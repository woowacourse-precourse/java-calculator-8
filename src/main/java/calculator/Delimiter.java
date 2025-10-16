package calculator;

public class Delimiter {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\n";
    private static final String DEFAULT_DELIMITER = ",|:";

    public static String extract(String input) {
        if (hasCustomDelimiter(input)) {
            String customDelimiter = extractCustomDelimiter(input);
            return DEFAULT_DELIMITER + "|" + customDelimiter;
        }
        return DEFAULT_DELIMITER;
    }

    private static boolean hasCustomDelimiter(String input) {
        return input.startsWith(CUSTOM_DELIMITER_PREFIX);
    }

    private static String extractCustomDelimiter(String input) {
        int delimiterEndIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        return input.substring(CUSTOM_DELIMITER_PREFIX.length(), delimiterEndIndex);
    }
}