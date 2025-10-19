package calculator.model;

import java.util.Arrays;
import java.util.regex.Pattern;

public class StringAddCalculator {
    private static final String DEFAULT_DELIMITERS = "[,:]";
    private static final String CUSTOM_PREFIX = "//";
    private static final String NEW_LINE = "\n";
    private static final Pattern NUMBER_PATTERN = Pattern.compile("-?\\d+"); // 정수 형태 감지

    public int sum(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] tokens = tokenize(input);
        validateTokens(tokens); // ✅ 유효성 검증 추가

        return Arrays.stream(tokens)
                .mapToInt(Integer::parseInt)
                .sum();
    }

    private String[] tokenize(String input) {
        if (input.startsWith(CUSTOM_PREFIX)) {
            int idx = input.indexOf(NEW_LINE);
            if (idx < 0) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다. 예: //;\\n1;2;3");
            }
            String custom = input.substring(CUSTOM_PREFIX.length(), idx);
            if (custom.length() != 1) {
                throw new IllegalArgumentException("커스텀 구분자는 한 글자여야 합니다.");
            }
            String numbers = input.substring(idx + 1);
            String regex = DEFAULT_DELIMITERS + "|" + Pattern.quote(custom);
            return numbers.split(regex, -1);
        }
        return input.split(DEFAULT_DELIMITERS, -1);
    }

    private void validateTokens(String[] tokens) {
        for (String token : tokens) {
            // 1️⃣ 빈 값 체크
            if (token == null || token.isEmpty()) {
                throw new IllegalArgumentException("연속 구분자 또는 빈 값이 포함되어 있습니다.");
            }
            // 2️⃣ 비숫자 체크
            if (!NUMBER_PATTERN.matcher(token).matches()) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
            }
            // 3️⃣ 음수 체크
            int value = Integer.parseInt(token);
            if (value < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
            }
        }
    }
}
