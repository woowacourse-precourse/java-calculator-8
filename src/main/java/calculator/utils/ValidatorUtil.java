package calculator.utils;

import calculator.common.ErrorMessage;
import java.math.BigDecimal;
import java.util.Set;

public class ValidatorUtil {

    private static final String BLANK_SPACE = " ";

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

    public static void validateNumeric(final String token, final boolean dotIsDelimiter) {
        if (isBlank(token)) {
            throw new IllegalArgumentException(ErrorMessage.NON_BLANK_SPACE.getMessage());
        }

        final String intPattern = "-?\\d+";
        final String decPattern = "-?\\d+(?:\\.\\d+)?";
        final String pattern = dotIsDelimiter ? intPattern : decPattern;

        if (!token.matches(pattern)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_TOKEN.getMessage());
        }

        BigDecimal value = new BigDecimal(token);

        if (value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(ErrorMessage.NON_POSITIVE_NUMBER.getMessage());
        }
    }

    public static void validateSpaceUsage(final String text, final Set<String> delimiters) {

        if (text == null || text.isBlank()) {
            return;
        }

        final boolean hasPlainSpace = text.contains(BLANK_SPACE);
        final boolean spaceRegistered = delimiters.contains(BLANK_SPACE);

        if (hasPlainSpace && !spaceRegistered) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_TOKEN.getMessage());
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
