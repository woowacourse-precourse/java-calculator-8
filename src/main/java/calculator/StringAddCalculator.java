package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringAddCalculator {
    // 커스텀 구분자 형식: //<delim>\n<body>
    private static final Pattern CUSTOM_PATTERN = Pattern.compile("^//(.)\\n(.*)$"); // 문제 정의상 '문자 1개'
    private static final Pattern NUMERIC_PATTERN = Pattern.compile("\\d+");

    public static int add(String input) {
        // 1) 빈 입력/공백/NULL → 0
        if (input == null || input.isBlank()) {
            return 0;
        }

        // 2) 토큰 분리 (기본 구분자 또는 커스텀 구분자)
        String[] tokens = splitTokens(input);

        // 3) 검증 + 합산 (+ 오버플로 보호)
        int sum = 0;
        for (String token : tokens) {
            String t = token.trim();
            if (t.isEmpty()) {
                throw new IllegalArgumentException("빈 토큰은 허용되지 않습니다.");
            }
            int n = parsePositiveInt(t);    // 숫자 아님/음수 → 예외
            sum = safeAdd(sum, n);          // int 오버플로 → 예외
        }
        return sum;
    }

    private static String[] splitTokens(String input) {
        Matcher m = CUSTOM_PATTERN.matcher(input);
        if (m.matches()) {
            // 커스텀 구분자 1글자
            String delim = Pattern.quote(m.group(1));
            String body = m.group(2);
            if (body.isBlank()) {
                throw new IllegalArgumentException("숫자 본문이 비어 있습니다.");
            }
            return body.split(delim, -1); // -1: 빈 토큰도 잡아서 예외 처리
        }
        // 기본 구분자: , 또는 :
        return input.split("[,:]", -1);
    }

    private static int parsePositiveInt(String s) {
        // "양수" 정의: 문제에서 0 허용 여부가 모호하지만, 예시엔 0 미등장 → 0도 허용해도 무방.
        // 숫자가 아니면 예외
        if (!NUMERIC_PATTERN.matcher(s).matches()) {
            throw new IllegalArgumentException("숫자 형식이 아님: " + s);
        }
        // Integer 범위 내 변환
        int n;
        try {
            n = Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("정수 범위를 초과하는 숫자: " + s);
        }
        // 음수 금지 (정의상 양수/0만 허용)
        if (n < 0) {
            throw new IllegalArgumentException("음수 금지: " + s);
        }
        return n;
    }

    private static int safeAdd(int a, int b) {
        long tmp = (long) a + (long) b;
        if (tmp > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("합이 int 범위를 초과합니다.");
        }
        return (int) tmp;
    }
}
