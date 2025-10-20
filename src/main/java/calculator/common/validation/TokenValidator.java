package calculator.common.validation;

public final class TokenValidator {

    private TokenValidator() {}

    public static String requireNonBlankToken(String token) {
        if (token == null) {
            throw new IllegalArgumentException("빈 토큰이 포함되어 있습니다.");
        }
        String t = token.trim();
        if (t.isEmpty()) {
            throw new IllegalArgumentException("빈 토큰이 포함되어 있습니다.");
        }
        return t;
    }
}