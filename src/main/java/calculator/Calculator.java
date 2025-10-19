package calculator;

import java.math.BigInteger;
import java.util.List;

public class Calculator {
    private final Parser parser = new Parser();

    public BigInteger add(String input) {
        if (input == null) return BigInteger.ZERO;

        String s = input.trim();
        if (s.isEmpty()) return BigInteger.ZERO;

        List<String> tokens = parser.parse(s);

        BigInteger sum = BigInteger.ZERO;
        for (String raw : tokens) {
            String token = raw.trim();

            if (token.isEmpty()) {
                throw new IllegalArgumentException("빈 값(연속/선두/후미 구분자)은 허용되지 않습니다.");
            }
            if (token.charAt(0) == '-') {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + token);
            }
            if (!isDigits(token)) {
                throw new IllegalArgumentException("비숫자 토큰: '" + token + "'");
            }

            try {
                sum = sum.add(new BigInteger(token));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("정수 변환 실패: '" + token + "'", e);
            }
        }
        return sum;
    }

    private boolean isDigits(String s) {
        for (int i = 0; i < s.length(); i++) if (!Character.isDigit(s.charAt(i))) return false;
        return true;
    }
}