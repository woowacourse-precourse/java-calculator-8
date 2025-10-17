package calculator.domain;

import java.util.List;

public class Calculator {

    public int add(List<Integer> numbers) {
        if (isBlank(numbers)) {
            return 0;
        }

        int result = 0;
        for (int n : numbers) {
            validateIsContainNegativeInteger(n);
            try {
                result = Math.addExact(result, n);
            } catch (ArithmeticException e) {
                handleOverflow(result, n);
            }
        }
        return result;
    }

    private void validateIsContainNegativeInteger(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + n);
        }
    }

    private boolean isBlank(List<Integer> numbers) {
        return numbers == null || numbers.isEmpty();
    }


    private void handleOverflow(int a, int b) {
        throw new IllegalStateException(
                String.format("오버플로우 발생: %d + %d (int 범위 초과)", a, b)
        );
    }
}