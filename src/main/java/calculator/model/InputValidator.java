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

            boolean escapedNewline = false;
            if (suffixIndex == -1) {
                suffixIndex = input.indexOf("\\n");
                if (suffixIndex != -1) {
                    escapedNewline = true;
                }
            }
            if (suffixIndex == -1) return false;

            String customDelimiter = input.substring(CUSTOM_SEPARATOR_PREFIX.length(), suffixIndex);
            if (customDelimiter.isEmpty()) return false;

            int suffixLen = escapedNewline ? 2 : CUSTOM_SEPARATOR_SUFFIX.length();
            String numbersPart = input.substring(suffixIndex + suffixLen);
            if (numbersPart.isEmpty()) return false;

            String quote = Pattern.quote(customDelimiter);
            String[] tokens = numbersPart.split(quote, -1);
            if (tokens.length == 0) return false;

            for (String t : tokens) {
                if (t.isEmpty() || !t.matches("\\d+")) {
                    return false;
                }
            }
            return true;
        }

        String regexPattern = String.format(NUMBER_PATTERN, DEFAULT_DELIMITER);
        return input.matches(regexPattern);
    }
}