package calculator.domain;

import java.util.List;

public class NumbersToCalculate {

    private final List<Integer> numbers;

    public NumbersToCalculate(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public Integer getSumOfNumbers() {
        Integer result = 0;
        for (Integer number : numbers) {
            result += number;
        }
        return result;
    }
}
