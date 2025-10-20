package calculator;

final class PositiveInt {
    private final int value;

    private PositiveInt(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("양수만 입력할 수 있습니다: " + value);
        }
        this.value = value;
    }

    static PositiveInt from(String token) {
        if (token == null) throw new IllegalArgumentException("잘못된 입력입니다: null");
        String t = token.trim();
        if (t.isEmpty()) throw new IllegalArgumentException("잘못된 입력입니다: 빈 값이 포함되어 있습니다.");
        try {
            int n = Integer.parseInt(t);
            return new PositiveInt(n);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 형식이 잘못되었습니다: " + token);
        }
    }

    int intValue() {
        return value;
    }
}
