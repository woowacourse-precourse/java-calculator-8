package calculator.domain;

public class PositiveNumber {
    private final int value;

    public PositiveNumber(String input) {
        // 음수 여부 확인
        if (input.startsWith("-")) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + input);
        }

        // 숫자 형식 검증
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("잘못된 숫자 형식입니다: " + input);
        }

        this.value = Integer.parseInt(input);
    }

    public int getValue() {
        return value;
    }
}
