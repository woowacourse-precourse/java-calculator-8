package calculator;

import java.util.List;

public class Validator {
    public boolean validateInputIsEmpty(String input) {
        return input == null || input.isEmpty();
    }
    public int validateAndParseNumber(String textNumber) {
        int number;

        try {
            number = Integer.parseInt(textNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
        }

        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }
        return number;
    }
}
