package calculator.domain;

import java.util.List;

public class Calculator {
    public static int calculate(List<Integer> numbers) {
        int result = 0;

        for (int number : numbers) {
            result += number;
        }

        return result;
    }
}
