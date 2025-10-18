package calculator.domain;

import calculator.exception.ErrorCode;
import java.util.List;
import java.util.Objects;

public class Numbers {

    private static final int ZERO = 0;

    private final List<Integer> numbers;

    public Numbers(List<Integer> numbers) {
        validateNumbers(numbers);
        this.numbers = numbers;
    }

    private void validateNumbers(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException(ErrorCode.NULL_OR_EMPTY_NUMBERS.getMessage());
        }
        boolean isNegative = numbers.stream().anyMatch(number -> number <= ZERO);
        if (isNegative) {
            throw new IllegalArgumentException(ErrorCode.INVALID_NUMBERS.getMessage());
        }
    }

    public int sum() {
        return numbers.stream()
                .mapToInt(n -> n)
                .sum();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Numbers numbers1 = (Numbers) o;
        return Objects.equals(numbers, numbers1.numbers);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numbers);
    }
}
