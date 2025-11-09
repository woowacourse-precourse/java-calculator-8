package calculator.validator;

import calculator.exception.ErrorMessage;

public final class DelimiterValidator {

    public static final int MAX_DELIMITER_LENGTH = 1;

    private DelimiterValidator() {}

    public static void validateFormat(int prefixIndex, int suffixIndex) {
        if (hasPrefixOrSuffixOnly(prefixIndex, suffixIndex)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_DELIMITER_FORMAT);
        }
        if (prefixIndex > suffixIndex) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_DELIMITER_FORMAT);
        }
    }

    public static void validateLength(String delimiter) {
        if (delimiter.length() > MAX_DELIMITER_LENGTH) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_DELIMITER_LENGTH);
        }
    }

    private static boolean hasPrefixOrSuffixOnly(int prefixIndex, int suffixIndex) {
        return (prefixIndex == -1 && suffixIndex != -1) || (prefixIndex != -1 && suffixIndex == -1);
    }
}
