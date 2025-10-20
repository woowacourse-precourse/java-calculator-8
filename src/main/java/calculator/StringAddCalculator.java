package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringAddCalculator {
    private static final Pattern CUSTOM_PATTERN = Pattern.compile("^//(.+)\\n(.*)$");

    public static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }
        String[] tokens = splitTokens(input);
        int sum = 0;
        for (String token : tokens) {
            String t = token.trim();
            if (t.isEmpty()) {
                throw new IllegalArgumentException("빈 토큰은 허용되지 않습니다.");
            }
            int n = parsePositiveInt(t);
            sum = safeAdd(sum, n);
        }
        return sum;
    }

    private static String[] splitTokens(String input) {
        Matcher m = CUSTOM_PATTERN.matcher(input);
        if (m.matches()) {
            String delim = Pattern.quote(m.group(1));
            String body = m.group(2);
            return body.split(delim);
        }
        // 기본 구분자: 쉼표, 콜론
        return input.split("[,:]");
    }

    private static int parsePositiveInt(String s) {
        // 양수만 허용(0 허용 여부는 과제 정의에 따라; 여기선 0 허용)
        int n;
        try {
            if (!s.matches("\\d+")) throw new NumberFormatException();
            n = Integer.parseInt(s);
        } catch (Exception e) {
            throw new IllegalArgumentException("숫자 형식이 아님: " + s);
        }
        if (n < 0) throw new IllegalArgumentException("음수 금지: " + s);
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
