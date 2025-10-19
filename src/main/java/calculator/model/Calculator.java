package calculator.model;

import java.util.Arrays;

public class Calculator {

    private final Parser parser;

    public Calculator() {
        this.parser = new Parser();
    }

    public int calculate(String input) {
        int[] numbers = parser.parse(input);
        return getSum(numbers);
    }

    public int getSum(int[] numbers) {
        return Arrays.stream(numbers).sum();
    }
}