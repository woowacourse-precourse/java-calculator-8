package calculator.utils;

import calculator.common.ErrorMessage;

public class ValidatorUtil {

    private ValidatorUtil() {
    }

    public static void requireNonNull(final String input) {
        if (isNull(input)) {
            throw new IllegalArgumentException(ErrorMessage.NULL_INPUT.getMessage());
        }
    }

    public static void requireValidHeader(final boolean headerPresent, final boolean matched) {
        if (isInvalidHeader(headerPresent, matched)) {
            throw new IllegalArgumentException(ErrorMessage.MALFORMED_HEADER.getMessage());
        }
    }

    public static void validateCustomDelimiter(final String delimiter) {
        if (isBlank(delimiter)) {
            return;
        }

        if (containsDigit(delimiter)) {
            throw new IllegalArgumentException(ErrorMessage.DIGIT_NOT_ALLOWED_AS_DELIMITER.format(delimiter));
        }
    }

    private static boolean isNull(final String input) {
        return input == null;
    }

    private static boolean isBlank(final String text) {
        return text == null || text.isBlank();
    }

    private static boolean isInvalidHeader(final boolean headerPresent, final boolean matched) {
        return headerPresent && !matched;
    }

    private static boolean containsDigit(final String text) {
        return text.chars().anyMatch(Character::isDigit);
    }
}
