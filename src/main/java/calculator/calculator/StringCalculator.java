package calculator.calculator;

import java.util.List;

public class StringCalculator {

    private final Calculator calculator;

    public StringCalculator(final Calculator calculator) {
        this.calculator = calculator;
    }

    public long calculateSum(final List<String> rawNumbers) {
        validateIsNumber(rawNumbers);
        final List<Integer> numbers = rawNumbers.stream()
                .mapToInt(Integer::parseInt)
                .boxed()
                .toList();

        return calculator.calculateSum(numbers);
    }

    private void validateIsNumber(final List<String> rawNumbers) {
        if (rawNumbers.stream().anyMatch(s -> !s.matches("\\d+"))) {
            throw new IllegalArgumentException("숫자 형식이 아닌 문자열이 포함되어 있습니다.");
        }
    }
}
