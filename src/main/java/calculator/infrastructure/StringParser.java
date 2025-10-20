package calculator.infrastructure;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

import static calculator.utils.ErrorMessage.EMPTY_CUSTOM_DELIMITER;
import static calculator.utils.ErrorMessage.INVALID_CUSTOM_DELIMITER_SYNTAX;

public class StringParser {

    private StringParser() {

    }

    private static final String DEFAULT_DELIMITER_REGEX = "[,:]";
    private static final String CUSTOM_PREFIX_START = "/";
    private static final String CUSTOM_PREFIX_FULL = "//";
    private static final String NEWLINE_MARKER = "\\n";
    private static final String NULL_TO_ZERO = "0";
    private static final int CUSTOM_DELIMITER_INDEX = 2;

    public static List<String> from(String input) {
        if (input == null || input.isEmpty()) {
            return List.of(NULL_TO_ZERO);
        }

        String delimiter = DEFAULT_DELIMITER_REGEX;
        validateStratCharCustomDelimiter(input);

        if (input.startsWith(CUSTOM_PREFIX_FULL)) {
            int customDelimiterIndex = input.indexOf(NEWLINE_MARKER);
            validateCustomDelimiterSyntax(customDelimiterIndex);
            String customDelimiter = input.substring(CUSTOM_DELIMITER_INDEX, customDelimiterIndex);
            validateCustomDelimiter(customDelimiter);

            delimiter = Pattern.quote(customDelimiter);

            input = input.substring(customDelimiterIndex + CUSTOM_DELIMITER_INDEX);
        }

        return Arrays.asList(input.split(delimiter));
    }

    private static void validateStratCharCustomDelimiter(String input) {
        if (input.startsWith(CUSTOM_PREFIX_START) && !input.startsWith(CUSTOM_PREFIX_FULL)) {
            throw new IllegalArgumentException(INVALID_CUSTOM_DELIMITER_SYNTAX);
        }
    }

    private static void validateCustomDelimiter(String customDelimiter) {
        if (customDelimiter.isEmpty()) {
            throw new IllegalArgumentException(EMPTY_CUSTOM_DELIMITER);
        }
    }

    private static void validateCustomDelimiterSyntax(int newlineIndex) {
        if (newlineIndex == -1) {
            throw new IllegalArgumentException(INVALID_CUSTOM_DELIMITER_SYNTAX);
        }
    }
}
