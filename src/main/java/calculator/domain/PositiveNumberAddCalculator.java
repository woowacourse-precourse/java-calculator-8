package calculator.domain;

import java.util.List;

public class PositiveNumberAddCalculator extends AddCalculator {
    public PositiveNumberAddCalculator(List<Long> numbers) {
        super(numbers);

        boolean hasNotPositiveNumber = numbers.stream()
                .anyMatch(number -> number <= 0);
        if (hasNotPositiveNumber) {
            throw new IllegalArgumentException("0이하인 정수가 포함되어 있습니다.");
        }
    }
}
