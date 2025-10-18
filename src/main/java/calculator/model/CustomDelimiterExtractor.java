package calculator.model;

import java.util.regex.Pattern;

import static calculator.constants.Delimiter.CUSTOM_SEPARATOR_PREFIX;
import static calculator.constants.Delimiter.CUSTOM_SEPARATOR_SUFFIX;

public class CustomDelimiterExtractor {

    public static ParsedInput extract(String input) {
        input = input.replace("\\n", "\n");

        int suffixIndex = findSuffixIndex(input);
        if (suffixIndex == -1) {
            throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다. 입력: " + input);
        }

        String delimiter = extractDelimiter(input, suffixIndex);
        String numbersPart = extractNumbersPart(input);
        if (numbersPart.isEmpty()) {
            throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다. 입력: " + input);
        }

        String quote = Pattern.quote(delimiter);
        return new ParsedInput(numbersPart, quote);
    }

    private static int findSuffixIndex(String input) {
        return input.indexOf(CUSTOM_SEPARATOR_SUFFIX);
    }

    private static String extractDelimiter(String input, int suffixIndex) {
        return input.substring(CUSTOM_SEPARATOR_PREFIX.length(), suffixIndex);
    }

    private static String extractNumbersPart(String input) {
        int suffixIndex = input.indexOf(CUSTOM_SEPARATOR_SUFFIX);
        if (suffixIndex == -1) {
            throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다. 입력: " + input);
        }
        return input.substring(suffixIndex + CUSTOM_SEPARATOR_SUFFIX.length());
    }
}