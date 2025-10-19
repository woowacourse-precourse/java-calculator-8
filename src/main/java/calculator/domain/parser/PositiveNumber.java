package calculator.domain.parser;

public class PositiveNumber {
    private final int value;

    public PositiveNumber(String numStr) {
        this.value = parseAndValidate(numStr);
    }

    private int parseAndValidate(String numStr) {
        try {
            int parsedNum = Integer.parseInt(numStr);

            if (parsedNum < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + numStr);
            }
            return parsedNum;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("유효하지 않은 숫자 형식입니다: " + numStr, e);
        }
    }

    public int getValue() {
        return value;
    }

}
