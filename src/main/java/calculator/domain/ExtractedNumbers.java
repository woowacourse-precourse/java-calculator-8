package calculator.domain;

import java.util.List;
import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ExtractedNumbers that)) return false;
        return Objects.equals(numbers, that.numbers);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numbers);
    }
}
