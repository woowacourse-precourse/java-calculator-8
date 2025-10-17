package calculator;

import java.util.regex.Pattern;

final class StringAddCalculator {

    private static final Pattern DEFAULT_DELIMITERS = Pattern.compile("[,:]");

    private StringAddCalculator() {}

    public static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }
        Parsed parsed = parse(input);
        String[] tokens = split(parsed);
        int sum = 0;
        for (String token : tokens) {
            sum += parseNonNegativeInt(token);
        }
        return sum;
    }

    /** 기본 또는 커스텀 구분자 파싱 */
    private static Parsed parse(String input) {
        if (!input.startsWith("//")) {
            return new Parsed(DEFAULT_DELIMITERS, input);
        }
        // 실제 개행('\n') 우선, 없으면 리터럴 "\\n"도 허용
        int nl = input.indexOf('\n');
        int step = 1;
        if (nl < 0) {
            nl = input.indexOf("\\n");
            step = 2;
        }
        if (nl < 0) {
            throw new IllegalArgumentException("커스텀 구분자 선언 형식이 올바르지 않습니다");
        }
        String raw = input.substring(2, nl);
        if (raw.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 1문자여야 합니다");
        }
        Pattern delimiter = Pattern.compile(Pattern.quote(raw));
        String numbers = input.substring(nl + step);
        return new Parsed(delimiter, numbers);
    }

    /** 구분자로 숫자 문자열 분리 + 빈 토큰 검출 */
    private static String[] split(Parsed parsed) {
        String nums = parsed.numbers;
        if (nums.isBlank()) {
            return new String[0];
        }
        String[] result = parsed.delimiter.split(nums, -1); // -1: 빈 토큰 보존
        for (String t : result) {
            if (t.isBlank()) {
                throw new IllegalArgumentException("빈 숫자 토큰이 포함되어 있습니다");
            }
        }
        return result;
    }

    /** 숫자만 허용하고 음수 금지 */
    private static int parseNonNegativeInt(String token) {
        String s = token.trim();
        if (s.isEmpty()) {
            throw new IllegalArgumentException("빈 숫자 토큰이 포함되어 있습니다");
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!Character.isDigit(c)) {
                throw new IllegalArgumentException("숫자만 입력할 수 있습니다");
            }
        }
        int n = Integer.parseInt(s);
        if (n < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다");
        }
        return n;
    }

    /** 내부 전달용 DTO */
    private static final class Parsed {
        final Pattern delimiter;
        final String numbers;
        Parsed(Pattern delimiter, String numbers) {
            this.delimiter = delimiter;
            this.numbers = numbers;
        }
    }
}
