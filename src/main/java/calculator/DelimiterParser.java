package calculator;

public class DelimiterParser {
    private static final String CUSTOM_DELIMITER_COMMAND_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_COMMAND_POSTFIX = "\\n";
    private static final int CUSTOM_DELIMITER_LENGTH_MAX = 1;

    public static Delimiter inputToDelimiter(String userInput) {
        if (hasCustomDelimiter(userInput)) {
            validateCommand(userInput);
            String customDelimiter = extractCustomDelimiter(userInput);
            validateCustomDelimiter(customDelimiter);
            return new Delimiter(customDelimiter);
        }
        return new Delimiter();
    }

    private static boolean hasCustomDelimiter(String userInput) {
        return userInput.contains(CUSTOM_DELIMITER_COMMAND_PREFIX)
                && userInput.contains(CUSTOM_DELIMITER_COMMAND_POSTFIX);
    }

    private static String extractCustomDelimiter(String userInput) {
        int start = CUSTOM_DELIMITER_COMMAND_PREFIX.length();
        int end = userInput.indexOf(CUSTOM_DELIMITER_COMMAND_POSTFIX);
        return userInput.substring(start, end);
    }

    private static void validateCustomDelimiter(String customDelimiter) {
        validateCustomDelimiterEmpty(customDelimiter);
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

    private static void validateCustomDelimiterEmpty(String customDelimiter) {
        if (customDelimiter.isEmpty()) {
            String message = "커스텀 구분자 지정 문자가 입력되지 않았습니다.";
            throw new IllegalArgumentException(message);
        }
    }

    private static void validateCustomDelimiterBlank(String customDelimiter) {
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

    private static void validateCommand(String userInput) {
        int start = userInput.indexOf(CUSTOM_DELIMITER_COMMAND_PREFIX);
        int end = userInput.indexOf(CUSTOM_DELIMITER_COMMAND_POSTFIX);

        if (end != -1 && start > end) {
            String message = "커스텀 구분자 지정 명령이 잘못되었습니다. 올바른 명령:"
                    + CUSTOM_DELIMITER_COMMAND_PREFIX
                    + "<구분자>"
                    + CUSTOM_DELIMITER_COMMAND_POSTFIX;
            throw new IllegalArgumentException(message);
        }
        if (start != 0 && end != -1) {
            throw new IllegalArgumentException("커스텀 구분자는 문자열 앞부분에서 지정해야 합니다.");
        }
    }
}
