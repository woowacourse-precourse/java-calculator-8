package calculator;

import java.util.List;

public class Calculator {
    private final List<Number> numbers;

    public Calculator(List<Number> numbers) {
        this.numbers = numbers;
    }

    public int sum() {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }

        int total = 0;
        for (Number number : numbers) {
            total = number.addTo(total);
        }
        return total;
    }
}

