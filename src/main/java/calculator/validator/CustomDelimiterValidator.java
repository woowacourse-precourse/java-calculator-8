package calculator.validator;

public final class CustomDelimiterValidator {

    public static final int MAX_DELIMITER_LENGTH = 1;

    private CustomDelimiterValidator() {}

    public static void validateFormat(String input, int prefixIndex, int suffixIndex) {
        if (hasPrefixOrSuffixOnly(prefixIndex, suffixIndex)) {
            throw new IllegalArgumentException();
        }
    }

    public static void validateLength(String delimiter) {
        if (delimiter.length() > MAX_DELIMITER_LENGTH) {
            throw new IllegalArgumentException();
        }
    }

    private static boolean hasPrefixOrSuffixOnly(int prefixIndex, int suffixIndex) {
        return (prefixIndex == -1 && suffixIndex != -1) || (prefixIndex != -1 && suffixIndex == -1);
    }
}
