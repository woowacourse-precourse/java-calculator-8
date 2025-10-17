package calculator;

import java.util.Arrays;
import java.util.List;

public class ExpressionManager {
    private static final String BASE_DELIMITER = ",:";
    private static final String REGEX_OPEN_BRACKET = "[";
    private static final String REGEX_CLOSE_BRACKET = "]";
    private static final String CUSTOM_DELIMITER_COMMAND_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_COMMAND_POSTFIX = "\\n";
    private static final int CUSTOM_DELIMITER_LENGTH_MAX = 1;

    public static List<Integer> parseUserInputToNumbers(String userInput) {
        String customDelimiter = "";
        if (hasCustomDelimiter(userInput)) {
            customDelimiter = extractCustomDelimiter(userInput);
            validateCustomDelimiter(customDelimiter);
        }
        String expression = userInput;
        if (!customDelimiter.isEmpty()) {
            expression = extractExpression(userInput);
        }
        validateExpression(expression, customDelimiter);

        return parseExpressionToNumbers(expression, customDelimiter);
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
        if (numbers.stream().anyMatch(num -> num <= 0)) {
            String message = "숫자는 양의 정수만 입력할 수 있습니다.";
            throw new IllegalArgumentException(message);
        }
    }

    private static List<Integer> parseTokensToNumbers(List<String> tokens) {
        try {
            return tokens.stream().map(Integer::parseInt).toList();
        } catch (NumberFormatException e) {
            String message = "숫자는 양의 정수만 입력할 수 있습니다.";
            throw new IllegalArgumentException(message);
        }
    }

    private static String extractExpression(String rawExpression) {
        int start = CUSTOM_DELIMITER_COMMAND_PREFIX.length() +
                CUSTOM_DELIMITER_LENGTH_MAX +
                CUSTOM_DELIMITER_COMMAND_POSTFIX.length();

        return rawExpression.substring(start);
    }

    private static void validateExpression(String expression, String customDelimiter) {
        if (!expression.matches("^[0-9"
                + BASE_DELIMITER
                + customDelimiter
                + "]+$")) {
            String message = "수식은 구분자와 아라비아 숫자로만 이루어져야합니다.";
            throw new IllegalArgumentException(message);
        }
    }

    private static void validateCustomDelimiter(String customDelimiter) {
        validateCustomDelimiterBlank(customDelimiter);
        validateCustomDelimiterLength(customDelimiter);
        validateDigit(customDelimiter);
    }

    private static void validateDigit(String customDelimiter) {
        if (hasDigit(customDelimiter)) {
            String message = "커스텀 구분자는 숫자로 지정할 수 없습니다.";
            throw new IllegalArgumentException(message);
        }
    }

    private static boolean hasDigit(String customDelimiter) {
        return customDelimiter.chars()
                .anyMatch(delimiter -> ('0' <= delimiter) && (delimiter <= '9'));
    }

    private static void validateCustomDelimiterBlank(String customDelimiter) {
        if (customDelimiter.isBlank()) {
            String message = "커스텀 구분자는 공백문자로 지정할 수 없습니다.";
            throw new IllegalArgumentException(message);
        }
        for (int i = 0; i < customDelimiter.length(); i++) {
            if (Character.isWhitespace(customDelimiter.charAt(i))) {
                String message = "커스텀 구분자는 공백문자로 지정할 수 없습니다.";
                throw new IllegalArgumentException(message);
            }
        }

    }

    private static void validateCustomDelimiterLength(String customDelimiter) {
        if (CUSTOM_DELIMITER_LENGTH_MAX < customDelimiter.length()) {
            String message = "커스텀 구분자는 문자 " + CUSTOM_DELIMITER_LENGTH_MAX + "개 까지만 지정 가능합니다.";
            throw new IllegalArgumentException(message);
        }
    }

    private static String extractCustomDelimiter(String rawExpression) {
        int start = CUSTOM_DELIMITER_COMMAND_PREFIX.length();
        int end = rawExpression.indexOf(CUSTOM_DELIMITER_COMMAND_POSTFIX);
        return rawExpression.substring(start, end);
    }

    private static boolean hasCustomDelimiter(String rawExpression) {
        return rawExpression.startsWith(CUSTOM_DELIMITER_COMMAND_PREFIX)
                && rawExpression.contains("\\n");
    }
}
