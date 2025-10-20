package calculator;

import java.util.Arrays;
import java.util.List;

public class ExpressionManager {
    private static final String REGEX_OPEN_BRACKET = "[";
    private static final String REGEX_CLOSE_BRACKET = "]";
    private static final String CUSTOM_DELIMITER_COMMAND_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_COMMAND_POSTFIX = "\\n";

    public static Numbers parseUserInputToNumbers(String userInput) {
        Delimiter delimiter = DelimiterParser.inputToDelimiter(userInput);

        String expression = userInput;
        if (delimiter.hasCustomDelimiter()) {
            expression = extractExpression(userInput, delimiter);
        }

        if (expression.isEmpty()) {
            return Numbers.of(List.of());
        }

        validateExpression(expression, delimiter);

        return parseExpressionToNumbers(expression, delimiter.getDelimiters());
    }

    private static Numbers parseExpressionToNumbers(String expression, String delimiters) {
        String delimiterRegex = REGEX_OPEN_BRACKET
                + delimiters
                + REGEX_CLOSE_BRACKET;
        List<String> tokens = Arrays
                .stream(expression.split(delimiterRegex, -1))
                .toList();
        Numbers numbers = Numbers.of(tokens);

        return numbers;
    }

    private static String extractExpression(String rawExpression, Delimiter delimiter) {
        int start = CUSTOM_DELIMITER_COMMAND_PREFIX.length() +
                delimiter.getCustomDelimiter().length() +
                CUSTOM_DELIMITER_COMMAND_POSTFIX.length();

        return rawExpression.substring(start);
    }

    private static void validateExpression(String expression, Delimiter delimiter) {
        if (!expression.matches("^[0-9"
                + delimiter.getDelimiters()
                + "]+$")) {
            String message = "수식은 구분자와 아라비아 숫자로만 이루어져야합니다.";
            throw new IllegalArgumentException(message);
        }
    }
}
