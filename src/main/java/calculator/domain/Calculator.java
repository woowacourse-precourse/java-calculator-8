package calculator.domain;

import static calculator.common.exception.ExceptionMessage.CANNOT_INPUT_NEGATIVE_INTEGER;
import static calculator.common.exception.ExceptionMessage.CANNOT_INPUT_NULL;
import static calculator.common.exception.ExceptionMessage.EMPTY_NUMBER_LIST;
import static calculator.common.exception.ExceptionMessage.OVERFLOW_OCCURRED;

import java.util.List;

public class Calculator {

    public static final int ZERO = 0;

    public int add(List<Integer> numbers) {
        validateIsEmptyList(numbers);

        int result = ZERO;
        for (Integer num : numbers) {
            validateNumber(num);
            try {
                result = Math.addExact(result, num);
            } catch (ArithmeticException e) {
                handleOverflow(result, num);
            }
        }
        return result;
    }

    private void validateIsEmptyList(List<Integer> numbers) {
        if (isNullOrEmpty(numbers)) {
            throw new IllegalArgumentException(EMPTY_NUMBER_LIST);
        }
    }

    private boolean isNullOrEmpty(List<Integer> numbers) {
        return numbers == null || numbers.isEmpty();
    }

    private void validateNumber(Integer num) {
        validateNotNull(num);
        validateNonNegative(num);
    }

    private void validateNotNull(Integer boxed) {
        if (boxed == null) {
            throw new IllegalArgumentException(CANNOT_INPUT_NULL);
        }
    }

    private void validateNonNegative(int n) {
        if (n < ZERO) {
            throw new IllegalArgumentException(CANNOT_INPUT_NEGATIVE_INTEGER + n);
        }
    }

    private void handleOverflow(int a, int b) {
        throw new IllegalStateException(
                String.format(OVERFLOW_OCCURRED, a, b)
        );
    }
}