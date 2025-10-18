package calculator;

import java.util.List;

public class Calculator {
    public static Integer add(List<Integer> numbers) {
        Integer result = 0;
        for (Integer number : numbers) {
            if (number < 0) {
                throw new IllegalArgumentException();
            }
            result += number;
        }
        return result;
    }
}
