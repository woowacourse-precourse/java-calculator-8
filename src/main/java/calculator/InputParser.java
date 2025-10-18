package calculator;

public class InputParser {
    private static final String DEFAULT_DELIMITER_PATTERN = ",|:";
    private static final String CUSTOM_HEADER_PREFIX = "//";
    private static final String CUSTOM_HEADER_POSTFIX = "\\n";

    public String[] parse(String input) {
        if (input == null) input = "";

        if (hasCustomHeader(input)) {
            validateHeaderClosed(input);
        }

        String delimiterPattern = extractDelimiterPattern(input);
        String numbers = extractNumbersPart(input);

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
            throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다. 예: //;\\n1;2 형태여야 합니다.");
        }

        return DEFAULT_DELIMITER_PATTERN + "|" + customDelimiter;
    }

    private String extractNumbersPart(String input) {
        if (hasNoCustomHeader(input)) {
            return input;
        }

        int endIndex = input.indexOf(CUSTOM_HEADER_POSTFIX) + CUSTOM_HEADER_POSTFIX.length();
        return input.substring(endIndex);
    }

    private boolean hasNoCustomHeader(String input) {
        return !input.startsWith(CUSTOM_HEADER_PREFIX);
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
}


