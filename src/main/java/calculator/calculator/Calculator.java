package calculator.calculator;

import java.util.List;

public class Calculator {

    public long calculateSum(final List<Integer> numbers) {
        return numbers.stream()
                .mapToLong(Integer::longValue)
                .sum();
    }
}
