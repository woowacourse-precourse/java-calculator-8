package calculator.domain;

import java.util.List;

public class ExtractedNumbers {

    private final List<Integer> numbers;

    public ExtractedNumbers(List<Integer> numbers) {
        validateNegativeNumbers(numbers);
        this.numbers = List.copyOf(numbers);
    }

    private void validateNegativeNumbers(List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number < 0) {
                throw new IllegalArgumentException("사용자는 음수를 입력할 수 없습니다");
            }
        }
    }

    public Integer sum() {
        int result = 0;

        for (Integer number : numbers) {
            result += number;
        }

        return result;
    }
}
