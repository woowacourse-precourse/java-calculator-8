package calculator.domain;

public record PositiveNumber(int value) {

    public PositiveNumber {
        if (value <= 0) {
            throw new IllegalArgumentException("양수만 허용합니다: " + value);
        }
    }

    public static PositiveNumber from(String token) {
        if (token.isEmpty()) {
            throw new IllegalArgumentException("숫자 토큰이 비어있습니다.");
        }

        try {
            return new PositiveNumber(Integer.parseInt(token));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력 가능합니다: " + token);
        }
    }
}
