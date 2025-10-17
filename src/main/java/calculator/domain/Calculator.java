package calculator.domain;

import java.util.List;

public class Calculator {

    public int add(List<Integer> numbers) {
        int result = 0;
        for (int n : numbers) {
            try {
                result = Math.addExact(result, n);
            } catch (ArithmeticException e) {
                handleOverflow(result, n);
            }
        }
        return result;
    }

    private void handleOverflow(int a, int b) {
        throw new IllegalStateException(
                String.format("오버플로우 발생: %d + %d (int 범위 초과)", a, b)
        );
    }
}