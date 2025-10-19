package config;

public class InputValidator {
    public static void validateRawInput(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력값이 null 입니다.");
        }
    }

    public static void validateNumberToken(String token) {
        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException("비어 있는 숫자 토큰이 있습니다.");
        }
        for (int i = 0; i < token.length(); i++) {
            char ch = token.charAt(i);
            if (ch < '0' || ch > '9') {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
            }
        }
    }
}
