package calculator;

import java.util.Arrays;
import java.util.List;

public class ExpressionManager {
    private static final String BASE_DELIMITER = ",:";
    private static final String REGEX_OPEN_BRACKET = "[";
    private static final String REGEX_CLOSE_BRACKET = "]";
    private static final String CUSTOM_DELIMITER_COMMAND_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_COMMAND_POSTFIX = "\\n";

    public static List<Integer> parseUserInputToNumbers(String userInput) {
        if (userInput.isBlank()) {
            return List.of();
        }
        Delimiter delimiter = DelimiterParser.inputToDelimiter(userInput);

        String expression = userInput;
        if (delimiter.hasCustomDelimiter()) {
            expression = extractExpression(userInput, delimiter);
        }
        validateExpression(expression, delimiter);

        return parseExpressionToNumbers(expression, delimiter.getCustomDelimiter());
    }

    private static List<Integer> parseExpressionToNumbers(String expression, String customDelimiter) {
        String delimiterRegex = REGEX_OPEN_BRACKET
                + BASE_DELIMITER
                + customDelimiter
                + REGEX_CLOSE_BRACKET;
        List<String> tokens = Arrays.stream(expression.split(delimiterRegex)).toList();
        List<Integer> numbers = parseTokensToNumbers(tokens);
        validateNumbers(numbers);
        return numbers;
    }

    private static void validateNumbers(List<Integer> numbers) {
        if (hasNonPositiveInteger(numbers)) {
            String message = "숫자는 양의 정수만 입력할 수 있습니다.";
            throw new IllegalArgumentException(message);
        }
    }

    private static boolean hasNonPositiveInteger(List<Integer> numbers) {
        return numbers.stream().anyMatch(num -> num <= 0);
    }

    private static List<Integer> parseTokensToNumbers(List<String> tokens) {
        try {
            return tokens.stream().map(Integer::parseInt).toList();
        } catch (NumberFormatException e) {
            String message = "숫자는 양의 정수만 입력할 수 있습니다.";
            throw new IllegalArgumentException(message);
        }
    }

    private static String extractExpression(String rawExpression, Delimiter delimiter) {
        int start = CUSTOM_DELIMITER_COMMAND_PREFIX.length() +
                delimiter.getDelimiters().length() +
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
