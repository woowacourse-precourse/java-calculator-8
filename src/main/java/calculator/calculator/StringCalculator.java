package calculator.calculator;

import java.util.List;

public class StringCalculator {

    private final Calculator calculator;

    public StringCalculator(final Calculator calculator) {
        this.calculator = calculator;
    }

    public long calculateSum(final List<String> rawNumbers) {
        try {
            final List<Integer> numbers = rawNumbers.stream()
                    .mapToInt(Integer::parseInt)
                    .boxed()
                    .toList();

            return calculator.calculateSum(numbers);
        } catch (final NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }
}
