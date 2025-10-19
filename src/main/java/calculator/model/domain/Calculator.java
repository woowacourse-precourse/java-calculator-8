package calculator.model.domain;

import java.util.List;

public class Calculator {

    public int sum(List<String> numbers) {
        return numbers.stream()
                .mapToInt(Integer::parseInt)
                .sum();
    }
}
