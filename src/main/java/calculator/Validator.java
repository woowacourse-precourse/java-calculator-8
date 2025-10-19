package calculator;

import java.math.BigInteger;

final class Validator {
    private Validator() {}

    static BigInteger validate(String raw) {
        String token = raw.trim();

        // 빈 값 (연속/선두/후미 구분자)
        if (token.isEmpty()) {
            throw new IllegalArgumentException();
        }
        // 음수 금지
        if (token.charAt(0) == '-') {
            throw new IllegalArgumentException();
        }
        // 숫자만 허용
        if (!isDigits(token)) {
            throw new IllegalArgumentException();
        }

        try {
            return new BigInteger(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

    private static boolean isDigits(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) return false;
        }
        return true;
    }
}