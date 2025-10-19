package calculator;

import java.util.regex.Pattern;

public class InputParser {
    private static final String DEFAULT_DELIMITER_PATTERN = ",|:";
    private static final String CUSTOM_HEADER_PREFIX = "//";
    private static final String CUSTOM_HEADER_POSTFIX = "\\n";

    public String[] parse(String input) {
        if (input == null) {
            return new String[0];
        }

        if (hasCustomHeader(input)) {
            validateHeaderClosed(input);
        }

        String delimiterPattern = extractDelimiterPattern(input);
        String numbers = extractNumbersPart(input);

        if (!input.isEmpty() && numbers.trim().isEmpty()) {
            throw new IllegalArgumentException("구분자만 입력되었습니다. 숫자 본문이 없습니다.");
        }


        return numbers.split(delimiterPattern);
    }

    private String extractDelimiterPattern(String input) {
        if (hasNoCustomHeader(input)) {
            return DEFAULT_DELIMITER_PATTERN;
        }

        int startIndex = CUSTOM_HEADER_PREFIX.length();
        int endIndex = findHeaderEndIndex(input);

        String customDelimiter = input.substring(startIndex, endIndex);

        validateCustomDelimiter(customDelimiter);

        String safeDelimiter = escapeDelimiter(customDelimiter);
        return DEFAULT_DELIMITER_PATTERN + "|" + safeDelimiter;
    }

    private String extractNumbersPart(String input) {
        if (hasNoCustomHeader(input)) {
            return input;
        }
        int endIndex = findHeaderEndIndex(input);
        return input.substring(afterHeaderIndex(endIndex));
    }



    private boolean hasNoCustomHeader(String input) {
        return !hasCustomHeader(input);
    }

    private boolean hasCustomHeader(String input) {
        return input.startsWith(CUSTOM_HEADER_PREFIX);
    }

    private int afterHeaderIndex(int headerEndIndex) {
        return headerEndIndex + CUSTOM_HEADER_POSTFIX.length();
    }

    private void validateHeaderClosed(String input) {
        int endIndex = findHeaderEndIndex(input);
        if (endIndex < 0) {
            throw new IllegalArgumentException("커스텀 헤더가 시작됐지만 종료 토큰을 찾지 못했습니다.");
        }
    }

    private void validateCustomDelimiter(String customDelimiter) {
        if (CUSTOM_HEADER_POSTFIX.equals(customDelimiter)) {
            throw new IllegalArgumentException("\\n은 구분자로 사용할 수 없습니다.");
        }
        if (customDelimiter == null || customDelimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
        }
    }

    private int findHeaderEndIndex(String input) {
        int startIndex = CUSTOM_HEADER_PREFIX.length();
        int first = input.indexOf(CUSTOM_HEADER_POSTFIX, startIndex);
        if (first < 0) return -1;

        if (first == startIndex) {
            return input.indexOf(CUSTOM_HEADER_POSTFIX, first + CUSTOM_HEADER_POSTFIX.length());
        }
        return first;
    }

    private String escapeDelimiter(String delimiter) {
        return Pattern.quote(delimiter);
    }
}


