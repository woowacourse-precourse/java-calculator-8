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

        return sum(numbers, delimiterRegex);
    }
    private static int sum(String numbers, String delimiterRegex) {
        String[] tokens = numbers.split(delimiterRegex, -1); // 빈 토큰도 유지
        int total = 0;
        for (String token : tokens) {
            if (!token.isEmpty()) {
                total += Integer.parseInt(token);
            }
        }
        return total;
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
