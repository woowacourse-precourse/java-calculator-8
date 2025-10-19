package calculator.service;

import calculator.global.ErrorMessage;

import java.util.List;

public class CalculatorServiceV1 implements CalculatorService {

    @Override
    public Number calculate(List<Number> numbers) {

        return numbers.stream()
                .map(Number::longValue)
                .reduce(0L, (x, y) -> {
                    if (isOverflow(x, y))
                        throw new IllegalArgumentException(ErrorMessage.OVERR_FLOW_ERROR.getMessage());
                    return x + y;
                });
    }

    private boolean isOverflow(Long a, Long b) {
        return a > 0 && b > 0 && a > Long.MAX_VALUE - b;
    }
}
