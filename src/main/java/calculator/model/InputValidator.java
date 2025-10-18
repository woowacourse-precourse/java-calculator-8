package calculator.model;

import java.util.regex.Pattern;

import static calculator.constants.Delimiter.*;

public class InputValidator {

    private static final String NUMBER_PATTERN = "^[0-9]+(%s[0-9]+)*$";

    public static void validate(String input) {
        validateEmpty(input);
        validateFormat(input);
        validateNoNegative(input);
    }

    private static void validateEmpty(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("입력 값이 비어 있습니다.");
        }
    }

    private static void validateFormat(String input) {
        if (!hasValidFormat(input)) {
            throw new IllegalArgumentException("잘못된 형식의 입력입니다. 입력 값: " + input);
        }
    }

    private static void validateNoNegative(String input) {
        if (input.contains("-")) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }
    }

    private static boolean hasValidFormat(String input) {
        return input.startsWith(CUSTOM_SEPARATOR_PREFIX)
                ? validateCustomDelimiterFormat(input)
                : validateDefaultDelimiterFormat(input);
    }

    private static boolean validateCustomDelimiterFormat(String input) {
        int suffixIndex = findSuffixIndex(input);
        if (suffixIndex == -1) return false;

        String delimiter = extractDelimiter(input, suffixIndex);
        String numbersPart = extractNumbersPart(input, suffixIndex);
        if (delimiter.isEmpty() || numbersPart.isEmpty()) return false;

        return areAllNumbersValid(numbersPart, Pattern.quote(delimiter));
    }

    private static boolean validateDefaultDelimiterFormat(String input) {
        String regex = String.format(NUMBER_PATTERN, DEFAULT_DELIMITER);
        return input.matches(regex);
    }

    private static int findSuffixIndex(String input) {
        int index = input.indexOf(CUSTOM_SEPARATOR_SUFFIX);
        if (index != -1) return index;
        return input.indexOf("\\n");
    }

    private static String extractDelimiter(String input, int suffixIndex) {
        return input.substring(CUSTOM_SEPARATOR_PREFIX.length(), suffixIndex);
    }

    private static String extractNumbersPart(String input, int suffixIndex) {
        boolean escaped = input.contains("\\n");
        int suffixLen = escaped ? 2 : CUSTOM_SEPARATOR_SUFFIX.length();
        return input.substring(suffixIndex + suffixLen);
    }

    private static boolean areAllNumbersValid(String numbersPart, String delimiterRegex) {
        String[] tokens = numbersPart.split(delimiterRegex, -1);
        if (tokens.length == 0) return false;
        for (String token : tokens) {
            if (token.isEmpty() || !token.matches("\\d+")) return false;
        }
        return true;
    }
}