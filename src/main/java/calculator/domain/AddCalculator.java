package calculator.domain;

import java.util.List;

public class AddCalculator {
    private List<Long> numbers;
    public AddCalculator(List<Long> numbers) {
        this.numbers = numbers;
    }
    public long sum() {
        return numbers.stream().mapToLong(Long::longValue).sum();
    }
}
