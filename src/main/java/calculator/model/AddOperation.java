package calculator.model;

import java.util.List;

public class AddOperation implements Operation {
    @Override
    public int calculate(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }
}