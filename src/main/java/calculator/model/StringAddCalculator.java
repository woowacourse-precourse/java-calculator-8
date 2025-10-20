package calculator.model;

import java.util.List;

public final class StringAddCalculator {
    public int sum(List<Integer> numbers) {
        int sum = 0;
        for (int n : numbers) {
            sum += new PositiveNumber(n).value();
        }
        return sum;
    }
}