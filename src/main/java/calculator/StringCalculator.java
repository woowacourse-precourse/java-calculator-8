package calculator;

import java.util.List;

public final class StringCalculator {

    private final Calculator calculator;

    public StringCalculator(final Calculator calculator) {
        this.calculator = calculator;
    }

    public long calculateSum(final String text) {
        final List<Integer> numbers = List.of();

        return calculator.calculateSum(numbers);
    }
}
