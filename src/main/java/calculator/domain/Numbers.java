package calculator.domain;

import java.util.List;


public class Numbers {
    private final List<Number> numbers;

    public Numbers(List<Number> numbers) {
        this.numbers = numbers;
    }

    public static Numbers from(List<String> input) {
        return new Numbers(
                input.stream()
                        .map(Number::from)
                        .toList()
        );
    }

    public int calculate() {
        return numbers.stream()
                .mapToInt(Number::getNumber)
                .sum();
    }

}
