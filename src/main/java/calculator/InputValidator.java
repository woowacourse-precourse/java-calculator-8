package calculator;

public class InputValidator {

    public void validate(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력값이 null입니다.");
        }
    }

    public void validatePositive(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("양수만 입력할 수 있습니다.");
        }
    }

    public void validateCustomDelimiterFormat(String input) {
        if (!input.contains("\n") && !input.contains("\\n")) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
        }
    }
}