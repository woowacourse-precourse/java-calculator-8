package calculator.model;

import java.util.List;
import java.util.stream.Stream;

public class NumberList {

    private final List<Integer> numbers;

    public NumberList(List<Integer> numbers) {
        validateNumberPositive(numbers);
        this.numbers = numbers;
    }

    private void validateNumberPositive(List<Integer> numbers) {
        if (numbers.isEmpty()) {
            return;
        }

        boolean allPositive = numbers.stream().allMatch(i -> i > 0);
        if (!allPositive) {
            throw new IllegalArgumentException("모든 숫자는 양수여야합니다.");
        }
    }

    public Stream<Integer> stream() {
        return numbers.stream();
    }

    public boolean isEmpty() {
        return numbers.isEmpty();
    }
}
