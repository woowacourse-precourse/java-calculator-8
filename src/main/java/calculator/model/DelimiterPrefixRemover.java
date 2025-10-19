package calculator.model;

public class DelimiterPrefixRemover {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";

    public String remove(String input) {
        if (input == null || !input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return input;
        }

        int delimiterEndIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        if (delimiterEndIndex == -1) {
            return input;
        }

        return input.substring(delimiterEndIndex + CUSTOM_DELIMITER_SUFFIX.length());
    }
}
