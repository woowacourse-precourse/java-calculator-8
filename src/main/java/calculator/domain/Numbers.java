package calculator.domain;

import calculator.exception.ErrorCode;
import java.util.Objects;
import java.util.Set;

public class Numbers {

    private final Set<Integer> numbers;

    public Numbers(Set<Integer> numbers) {
        validateNumbers(numbers);
        this.numbers = numbers;
    }

    private void validateNumbers(Set<Integer> numbers) {
        if(numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException(ErrorCode.NULL_OR_EMPTY_NUMBERS.getMessage());
        }
        boolean minus = numbers.stream().anyMatch(number -> number < 1);
        if(minus) {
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
