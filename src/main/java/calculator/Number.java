package calculator;

public class Number {
    private final int value;
    public static final Number ZERO = new Number(0);

    public Number(String textValue) {
        int parsedValue;
        try {
            // 숫자 이외의 값 처리
            parsedValue = Integer.parseInt(textValue);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 이외의 값은 허용되지 않습니다.");
        }
        // 음수 처리
        validatePositive(parsedValue);
        this.value = parsedValue;
    }

    private Number(int value) {
        validatePositive(value);
        this.value = value;
    }

    private void validatePositive(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다.");
        }
    }

    public Number add(Number other) {
        try {
            // 오버플로우 감지
            int sum = Math.addExact(this.value, other.toInt());
            return new Number(sum);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("덧셈 계산 중 오버플로우가 발생했습니다.");
        }
    }

    public int toInt() {
        return value;
    }
}
