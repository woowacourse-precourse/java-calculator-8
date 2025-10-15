package calculator.domain;

import java.util.List;

public class PositiveNumberAddCalculator extends AddCalculator {
    @Override
    public long sum(List<Long> numbers) {
        boolean hasNotPositiveNumber = numbers.stream()
                .anyMatch(number -> number <= 0);
        if (hasNotPositiveNumber) {
            throw new IllegalArgumentException("0이하인 정수가 포함되어 있습니다.");
        }
        return super.sum(numbers);
    }
}
