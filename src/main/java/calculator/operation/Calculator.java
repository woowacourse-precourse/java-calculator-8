package calculator.operation;

import calculator.exception.ExceptionUtils;
import calculator.exception.IllegalArgumentExceptionEnum;

import java.util.List;

public class Calculator {
    public Calculator() {
    }

    public static int sum(List<Integer> numbers) {
        int result = 0;
        for(Integer number : numbers) {
            try {
                result = Math.addExact(result, number);
            } catch (Exception e) {
                ExceptionUtils.throwIllegalArgumentException(IllegalArgumentExceptionEnum.NUMBER_OVERFLOW);
            }
        }
        return result;
    }
}
