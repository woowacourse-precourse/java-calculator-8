package calculator.domain;

import java.util.List;

public class Calculator {
    private static final String EXCEPTION_MINUS_NUM_MESSAGE = "음수 값이 포함되어 있습니다.";

    public static int calculate(List<Integer> numbers) {
        if (numbers == null) {
            return 0;
        }
        numbers.forEach(Calculator::validateNum);
        return numbers.stream().mapToInt(Integer::intValue).sum();
    }

    public static void validateNum(Integer i) {
        if (i < 0) {
            throw new IllegalArgumentException(EXCEPTION_MINUS_NUM_MESSAGE);
        }
    }
}
