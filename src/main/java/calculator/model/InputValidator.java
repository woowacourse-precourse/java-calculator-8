package calculator.model;

import java.util.regex.Pattern;

import static calculator.constants.Delimiter.*;

public class InputValidator {

    private static final String NUMBER_PATTERN = "^[0-9]+(%s[0-9]+)*$";

    public static void validate(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("입력 값이 비어 있습니다.");
        }
        if (!isValidInput(input)) {
            throw new IllegalArgumentException("잘못된 형식의 입력입니다. 입력 값: " + input);
        }
        if (input.contains("-")) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }
    }

    private static boolean isValidInput(String input) {
        if (input.startsWith(CUSTOM_SEPARATOR_PREFIX)) {
            int suffixIndex = input.indexOf(CUSTOM_SEPARATOR_SUFFIX);
            if (suffixIndex == -1) return false;

            String customDelimiter = input.substring(CUSTOM_SEPARATOR_PREFIX.length(), suffixIndex);
            if (customDelimiter.isEmpty()) return false;

            String numbersPart = input.substring(suffixIndex + CUSTOM_SEPARATOR_SUFFIX.length());
            if (numbersPart.isEmpty()) return false;

            String quote = Pattern.quote(customDelimiter);
            String regexPattern = String.format(NUMBER_PATTERN, quote);
            return numbersPart.matches(regexPattern);
        }

        String regexPattern = String.format(NUMBER_PATTERN, DEFAULT_DELIMITER);
        return input.matches(regexPattern);
    }
}
