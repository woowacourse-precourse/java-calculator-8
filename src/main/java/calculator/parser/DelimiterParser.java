package calculator.parser;

import java.util.regex.Pattern;

public class DelimiterParser {

    public static final String INVALID_CUSTOM_FORMAT = "잘못된 커스텀 구분자 형식입니다.";
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_PREFIX = "//";
    private static final String CUSTOM_SUFFIX = "\n";

    public DelimiterInfo parse(String input) {
        if (!input.startsWith(CUSTOM_PREFIX)) {
            return new DelimiterInfo(DEFAULT_DELIMITER, input);
        }

        int endIndex = input.indexOf(CUSTOM_SUFFIX);
        if (endIndex == -1) {
            throw new IllegalArgumentException(INVALID_CUSTOM_FORMAT);
        }

        String part = input.substring(CUSTOM_PREFIX.length(), endIndex);
        if (part.isEmpty()) {
            throw new IllegalArgumentException(INVALID_CUSTOM_FORMAT);
        }

        char firstPart = part.charAt(0);
        String delimiter = DEFAULT_DELIMITER + "|" + Pattern.quote(String.valueOf(firstPart));
        String numbers = input.substring(endIndex + CUSTOM_SUFFIX.length());

        return new DelimiterInfo(delimiter, numbers);
    }

}
