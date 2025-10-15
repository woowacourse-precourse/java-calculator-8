package calculator.model;

import java.util.List;
import java.util.stream.Stream;

public class NumberList {

    private final List<Integer> numbers;

    public NumberList(List<Integer> numbers) {
        validateListSize(numbers);
        validateNumberPositive(numbers);
        this.numbers = numbers;
    }

    private void validateListSize(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("숫자 리스트가 비어 있거나 null입니다. 최소 1개 이상의 숫자가 필요합니다.");
        }
    }

    private void validateNumberPositive(List<Integer> numbers) {
        boolean allPositive = numbers.stream().allMatch(i -> i > 0);
        if (!allPositive) {
            throw new IllegalArgumentException("모든 숫자는 양수여야합니다.");
        }
    }

    public Stream<Integer> stream() {
        return numbers.stream();
    }
}
