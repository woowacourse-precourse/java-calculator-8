package calculator.processor;

import java.util.List;

public class CalculateProcessor {

    public int calculate(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }
}
