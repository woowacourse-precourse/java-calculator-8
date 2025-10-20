package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class StringCalculator {
    private static final String DEFAULT_DELIMITER_REGEX = ",|:";
    private static final Pattern CUSTOM_DELIMITER_PATTERN =
            Pattern.compile("^//(.+)\\\\n(.*)$");

    public static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }

        String numbers = input;
        String delimiterRegex = DEFAULT_DELIMITER_REGEX;

        // 커스텀 구분자 처리
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (matcher.matches()) {
            String rawDelimiter = matcher.group(1);
            numbers = matcher.group(2);

            validateCustomDelimiter(rawDelimiter);

            // 메타문자 안전 처리
            delimiterRegex = Pattern.quote(rawDelimiter);

            if (numbers.isEmpty()) {
                throw new IllegalArgumentException("숫자가 없습니다.");
            }
        }
        return sum(numbers, delimiterRegex);
    }
    private static int sum(String numbers, String delimiterRegex) {
        // 형식 검증: 후행/선행/연속 구분자 차단
        String valid = delimiterRegex.equals(DEFAULT_DELIMITER_REGEX)
                ? "^[1-9]\\d*(?:[,:][1-9]\\d*)*$"
                : "^[1-9]\\d*(?:" + delimiterRegex + "[1-9]\\d*)*$";

        if (!Pattern.compile(valid).matcher(numbers).matches()) {
            throw new IllegalArgumentException("형식이 올바르지 않습니다.");
        }

        String[] tokens = numbers.split(delimiterRegex, -1); // 빈 토큰도 유지
        int total = 0;

        for (String token : tokens) {
            if (token.isEmpty()) {
                throw new IllegalArgumentException("구분자가 연속되었거나 위치가 잘못되었습니다.");
            }
            total += parsePositiveInteger(token);
        }

        return total;
    }

    private static void validateCustomDelimiter(String delimiter) {
        if (delimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자는 비어있을 수 없습니다.");
        }
        if (delimiter.trim().isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자는 공백만으로 구성될 수 없습니다.");
        }
        if (delimiter.matches(".*\\d.*")) {
            throw new IllegalArgumentException("커스텀 구분자는 숫자를 포함할 수 없습니다.");
        }
    }
    private static int parsePositiveInteger(String token) {
        try {
            int n = Integer.parseInt(token);
            if (n <= 0) {
                throw new IllegalArgumentException("양수만 입력 가능합니다: " + token);
            }
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("올바른 숫자 형식이 아닙니다: " + token);
        }
    }
}
