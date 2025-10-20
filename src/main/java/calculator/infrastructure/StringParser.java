package calculator.infrastructure;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

import static calculator.utils.ErrorMessage.EMPTY_CUSTOM_DELIMITER;
import static calculator.utils.ErrorMessage.INVALID_CUSTOM_DELIMITER_SYNTAX;

public class StringParser {

    public static List<String> from(String input) {
        if (input == null || input.isEmpty()) {
            return List.of("0");
        }

        String delimiter = "[,:]";
        validateStratCharCustomDelimiter(input);

        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\\n");
            validateCustomDelimiterSyntax(newlineIndex);
            String customDelimiter = input.substring(2, newlineIndex);
            validateCustomDelimiter(customDelimiter);

            delimiter = Pattern.quote(customDelimiter);

            input = input.substring(newlineIndex + 2);
        }

        return Arrays.asList(input.split(delimiter));
    }

    private static void validateStratCharCustomDelimiter(String input) {
        if (input.startsWith("/") && !input.startsWith("//")) {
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
