package calculator;

public class PositiveNumber {
    private final int number;

    public PositiveNumber(String text) throws IllegalArgumentException {
        int parsedNumber = parseToInt(text);
        validateIsPositive(parsedNumber);
        this.number = parsedNumber;
    }

    private int parseToInt(String text) throws IllegalArgumentException {
        if (text == null) {
            throw new IllegalArgumentException("입력값은 null이 될 수 없습니다.");
        }
        if (text.isEmpty()) {
            throw new IllegalArgumentException("입력값은 빈 문자열이 될 수 없습니다.");
        }
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 문자열은 정수로 변환할 수 없습니다. text : " + text);
        }
    }

    private void validateIsPositive(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("입력값은 양수여야 합니다.");
        }
    }

    public int getNumber() {
        return number;
    }
}
