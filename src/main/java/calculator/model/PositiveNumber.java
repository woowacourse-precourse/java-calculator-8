package calculator.model;

public final class PositiveNumber {
    private static final String MSG_NEGATIVE = "[입력오류] 음수 금지: 0 이상 입력";
    private final int value;

    public PositiveNumber(int value) {
        if (value < 0) throw new IllegalArgumentException(MSG_NEGATIVE);
        this.value = value;
    }

    public int value() {
        return value;
    }
}