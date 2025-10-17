package calculator;

import java.util.ArrayList;
import java.util.List;

public class ExpressionManager {
    private static final String DELIMITER_REGEX = "[,:]";
    private static final String CUSTOM_DELIMITER_COMMAND_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_COMMAND_POSTFIX = "\\n";
    private static final int CUSTOM_DELIMITER_LENGTH_MAX = 1;

    public static List<Integer> parseStringToNumbers(String rawExpression) {
        List<Integer> numbers = new ArrayList<>();

        if (hasCustomDelimiter(rawExpression)) {
            String customDelimiter = extractCustomDelimiter(rawExpression);
            validateCustomDelimiter(customDelimiter);
        }

        return numbers;
    }

    private static void validateCustomDelimiter(String customDelimiter) {
        validateBlank(customDelimiter);
        validateLength(customDelimiter);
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

    private static void validateBlank(String customDelimiter) {
        for (int i = 0; i < customDelimiter.length(); i++) {
            if (Character.isWhitespace(customDelimiter.charAt(i))) {
                String message = "커스텀 구분자는 공백문자로 지정할 수 없습니다.";
                throw new IllegalArgumentException(message);
            }
        }
    }

    private static void validateLength(String customDelimiter) {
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

    private static List<String> tokenize(String rawExpression) {
        return List.of(rawExpression.split(DELIMITER_REGEX));
    }
}
