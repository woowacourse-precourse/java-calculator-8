package calculator.domain;

import java.util.List;

public class AddCalculator {
    public long sum(List<Long> numbers) {
        return numbers.stream().mapToLong(Long::longValue).sum();
    }
}
