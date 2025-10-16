package calculator.parser;

import static calculator.domain.Delimiter.CUSTOM_PREFIX;
import static calculator.domain.Delimiter.CUSTOM_SUFFIX;

import calculator.validator.CustomDelimiterValidator;

public final class DelimiterParser {

    private DelimiterParser() {}

    public static String parse(String input) {
        int prefixIndex = input.indexOf(CUSTOM_PREFIX);
        int suffixIndex = input.indexOf(CUSTOM_SUFFIX);

        if (hasNoCustomDelimiter(prefixIndex, suffixIndex)) return "";

        CustomDelimiterValidator.validateFormat(input, prefixIndex, suffixIndex);

        String customDelimiter = extractCustomDelimiter(input, prefixIndex, suffixIndex);

        CustomDelimiterValidator.validateLength(customDelimiter);

        return customDelimiter;
    }

    private static boolean hasNoCustomDelimiter(int prefixIndex, int suffixIndex) {
        return prefixIndex == -1 && suffixIndex == -1;
    }

    private static String extractCustomDelimiter(String input, int prefixIndex, int suffixIndex) {
        return input.substring(prefixIndex + CUSTOM_PREFIX.length(), suffixIndex);
    }
}
