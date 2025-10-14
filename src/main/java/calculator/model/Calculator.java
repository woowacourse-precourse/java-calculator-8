package calculator.model;

import java.util.Arrays;

public class Calculator {

    public int getSum(int[] numbers) {
        return Arrays.stream(numbers).sum();
    }
}