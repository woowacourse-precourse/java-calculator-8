package calculator;

import java.util.Arrays;

public final class StringCalculator {
    private static final String DEFAULT_DELIMITERS_REGEX = ",|:";

    private StringCalculator() {}

    public static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }
        String normalized = input.trim();
        String[] tokens = normalized.split(DEFAULT_DELIMITERS_REGEX, -1); // 빈 토큰 보존
        return Arrays.stream(tokens)
                .map(StringCalculator::toPositiveInt)  // 다음 단계에서 검증 강화
                .reduce(0, Integer::sum);
    }

    private static int toPositiveInt(String token) {
        String t = token.trim();
        if (t.isEmpty()) {
            throw new IllegalArgumentException("빈 값은 허용되지 않습니다.");
        }
        try {
            return Integer.parseInt(t);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + t);
        }
    }
}
