package calculator.validation;

public class NumberValidator {
    public void validate(String numberString) {
        if (numberString == null || numberString.trim().isEmpty()) {
            throw new IllegalArgumentException("숫자 문자열이 비어있습니다.");
        }
    }

    public void validate(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
        }
    }
}