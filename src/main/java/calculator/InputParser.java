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
        int endIndex = input.indexOf(CUSTOM_HEADER_POSTFIX, startIndex);

        String customDelimiter = input.substring(startIndex, endIndex);
        if (customDelimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
        }

        String safeDelimiter = escapeDelimiter(customDelimiter);
        return DEFAULT_DELIMITER_PATTERN + "|" + safeDelimiter;
    }

    private String extractNumbersPart(String input) {
        if (hasNoCustomHeader(input)) {
            return input;
        }

        int endIndex = input.indexOf(CUSTOM_HEADER_POSTFIX) + CUSTOM_HEADER_POSTFIX.length();
        return input.substring(endIndex);
    }

    private boolean hasNoCustomHeader(String input) {
        return !hasCustomHeader(input);
    }

    private boolean hasCustomHeader(String input) {
        return input.startsWith(CUSTOM_HEADER_PREFIX);
    }

    private void validateHeaderClosed(String input) {
        int startIndex = CUSTOM_HEADER_PREFIX.length();
        int endIndex = input.indexOf(CUSTOM_HEADER_POSTFIX, startIndex);
        if (endIndex < 0) {
            throw new IllegalArgumentException("커스텀 헤더가 시작됐지만 종료 토큰을 찾지 못했습니다.");
        }
    }

    private String escapeDelimiter(String delimiter) {
        return Pattern.quote(delimiter);
    }
}


