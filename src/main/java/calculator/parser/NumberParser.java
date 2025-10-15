package calculator.parser;

public class NumberParser {

    public int parse(String number) {
        int parsedNumber = parseToInteger(number);
        validatePositive(parsedNumber);
        return parsedNumber;
    }

    private int parseToInteger(String number) {
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + number);
        }
    }

    private void validatePositive(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("음수 또는 0은 입력할 수 없습니다: " + number);
        }
    }
}
