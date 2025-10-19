package calculator.model;

import java.util.Arrays;

public class StringAddCalculator {
    private static final String DEFAULT_DELIMITERS = "[,:]";
    private static final String CUSTOM_PREFIX = "//";
    private static final String NEW_LINE = "\n";

    public int sum(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] tokens = tokenize(input);
        // ✅ 이 단계: 정수 변환 + 합산 (검증은 다음 단계)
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
            String regex = DEFAULT_DELIMITERS + "|" + java.util.regex.Pattern.quote(custom);
            return numbers.split(regex, -1); // -1: 빈 토큰 유지 (다음 단계 검증용)
        }
        return input.split(DEFAULT_DELIMITERS, -1);
    }
}
