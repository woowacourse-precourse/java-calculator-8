package calculator.util;

public class InputValidator implements Validator {
    @Override
    public void validate(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("[ERROR] 음수는 입력할 수 없습니다.");
        }
    }
}
