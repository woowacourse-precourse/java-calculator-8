package calculator;

import java.util.List;

public class Validator {
    public boolean validateInputIsEmpty(String input) {
        return input == null || input.isEmpty();
    }
    private void validateNegativeNumbers(List<Integer> numbers) {
        long negativeCount = numbers.stream()
            .filter(n -> n < 0)
            .count();

        if (negativeCount > 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }
    }
}
