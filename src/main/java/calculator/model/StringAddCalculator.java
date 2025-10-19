package calculator.model;

import java.util.Arrays;
import java.util.regex.Pattern;

public class StringAddCalculator {
    private static final String DEFAULT_DELIMITERS = "[,:]";
    private static final String CUSTOM_PREFIX = "//";
    private static final String NEWLINE_ACTUAL = "\n";   // 실제 개행
    private static final String NEWLINE_ESCAPED = "\\n"; // 리터럴 \n

    public int sum(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] tokens = tokenize(input);
        validateTokens(tokens);

        return Arrays.stream(tokens)
                .mapToInt(Integer::parseInt)
                .sum();
    }

    private String[] tokenize(String input) {
        if (input.startsWith(CUSTOM_PREFIX)) {
            // 먼저 실제 개행 탐색
            int idx = input.indexOf(NEWLINE_ACTUAL);

            // 실제 개행이 없으면, 리터럴 "\n" 탐색
            boolean usedEscaped = false;
            if (idx < 0) {
                idx = input.indexOf(NEWLINE_ESCAPED);
                usedEscaped = (idx >= 0);
            }
            if (idx < 0) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다. 예: //;\\n1;2;3");
            }

            String custom = input.substring(CUSTOM_PREFIX.length(), idx);
            if (custom.length() != 1) {
                throw new IllegalArgumentException("커스텀 구분자는 한 글자여야 합니다.");
            }

            // numbersPart는 어떤 구분자를 썼는지에 따라 자르기
            String numbers = input.substring(idx + (usedEscaped ? NEWLINE_ESCAPED.length() : NEWLINE_ACTUAL.length()));

            String regex = DEFAULT_DELIMITERS + "|" + Pattern.quote(custom);
            return numbers.split(regex, -1); // -1: 빈 토큰 보존
        }

        return input.split(DEFAULT_DELIMITERS, -1);
    }

    private static final Pattern NUMBER_PATTERN = Pattern.compile("-?\\d+");

    private void validateTokens(String[] tokens) {
        for (String token : tokens) {
            if (token == null || token.isEmpty()) {
                throw new IllegalArgumentException("연속 구분자 또는 빈 값이 포함되어 있습니다.");
            }
            if (!NUMBER_PATTERN.matcher(token).matches()) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
            }
            int value = Integer.parseInt(token);
            if (value < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
            }
        }
    }
}
