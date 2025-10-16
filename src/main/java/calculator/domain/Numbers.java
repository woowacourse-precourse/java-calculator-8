package calculator.domain;

import java.util.List;

public class Numbers {
    private final List<Integer> numbers;

    public Numbers(List<Integer> numbers) throws IllegalArgumentException {
        if (numbers.stream().anyMatch(number -> number < 0)) {
            throw new IllegalArgumentException();
        }
        this.numbers = numbers;
    }

    public int sum() {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }
}
