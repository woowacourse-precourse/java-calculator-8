package calculator.domain;

import static calculator.constant.ErrorMessage.POSITIVE_NUMBER_ONLY;

import calculator.util.NumberUtils;
import java.util.List;

public class Numbers {

    private final List<String> numbers;

    private Numbers(List<String> numbers) {
        this.numbers = numbers.stream()
                .map(String::strip)
                .toList();
        validateAllPositive();
    }

    static Numbers of(String[] tokens) {
        return new Numbers(List.of(tokens));
    }

    private void validateAllPositive() {
        boolean allPositive = numbers.stream().allMatch(NumberUtils::isPositive);
        if (!allPositive) {
            throw new IllegalArgumentException(POSITIVE_NUMBER_ONLY);
        }
    }

    public double sum() {
        return numbers.stream()
                .mapToDouble(Double::parseDouble)
                .sum();
    }
}
