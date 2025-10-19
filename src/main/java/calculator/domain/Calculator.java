package calculator.domain;

import java.util.List;

public class Calculator {
    private final List<Integer> numbers;
    private final int result;

    public Calculator(List<Integer> numbers) {
        this.numbers = numbers;
        this.result = calculateSum();
    }

    private int calculateSum() {
        return numbers.stream().mapToInt(Integer::intValue).sum();
    }

    public int getResult() {
        return result;
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
