package calculator.model;

import java.util.regex.Pattern;

import static calculator.constants.Delimiter.CUSTOM_SEPARATOR_PREFIX;
import static calculator.constants.Delimiter.CUSTOM_SEPARATOR_SUFFIX;

public class CustomDelimiterExtractor {

    public static ParsedInput extract(String input) {
        int suffixIndex = findSuffixIndex(input);
        if (suffixIndex == -1) {
            throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다. 입력: " + input);
        }

        String delimiter = extractDelimiter(input, suffixIndex);
        String numbersPart = extractNumbersPart(input, suffixIndex);
        String quote = Pattern.quote(delimiter);

        return new ParsedInput(numbersPart, quote);
    }

    private static int findSuffixIndex(String input) {
        int idx = input.indexOf(CUSTOM_SEPARATOR_SUFFIX);
        if (idx == -1) idx = input.indexOf("\\n");
        return idx;
    }

    private static String extractDelimiter(String input, int suffixIndex) {
        return input.substring(CUSTOM_SEPARATOR_PREFIX.length(), suffixIndex);
    }

    private static String extractNumbersPart(String input, int suffixIndex) {
        boolean escaped = input.contains("\\n");
        int suffixLen = escaped ? 2 : CUSTOM_SEPARATOR_SUFFIX.length();
        return input.substring(suffixIndex + suffixLen);
    }
}
