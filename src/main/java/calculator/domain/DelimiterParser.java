package calculator.domain;

import java.util.regex.Pattern;

public class DelimiterParser {

    public static final String INVALID_CUSTOM_FORMAT = "잘못된 커스텀 구분자 형식입니다.";
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_PREFIX = "//";
    private static final String CUSTOM_SUFFIX = "\n";

    public DelimiterInfo parse(String input) {
        if (isNotCustomDelimiter(input)) {
            return new DelimiterInfo(DEFAULT_DELIMITER, input);
        }

        int endIndex = input.indexOf(CUSTOM_SUFFIX);
        if (negativeOf(endIndex)) {
            throw new IllegalArgumentException(INVALID_CUSTOM_FORMAT);
        }

        String part = input.substring(CUSTOM_PREFIX.length(), endIndex);
        if (part.isEmpty()) {
            throw new IllegalArgumentException(INVALID_CUSTOM_FORMAT);
        }

        char firstPart = part.charAt(0);
        String delimiter = buildDelimiterPattern(firstPart);
        String numbers = getNumbersSubstring(input, endIndex);

        return new DelimiterInfo(delimiter, numbers);
    }

    private static String getNumbersSubstring(String input, int endIndex) {
        return input.substring(endIndex + CUSTOM_SUFFIX.length());
    }

    private static String buildDelimiterPattern(char firstPart) {
        return DEFAULT_DELIMITER + "|" + Pattern.quote(String.valueOf(firstPart));
    }

    private static boolean negativeOf(int endIndex) {
        return endIndex == -1;
    }

    private static boolean isNotCustomDelimiter(String input) {
        return !input.startsWith(CUSTOM_PREFIX);
    }

}
