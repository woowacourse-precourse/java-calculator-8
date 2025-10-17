package calculator.domain;

import java.util.List;

public class ExtractedNumbers {
    private final List<Double> numbers;

    public ExtractedNumbers(List<Double> numbers) {
        validateNoNegativeNumbers(numbers);
        this.numbers = List.copyOf(numbers);
    }

    private void validateNoNegativeNumbers(List<Double> numbers) {
        for (Double each : numbers) {
            if (each < 0) {
                throw new IllegalArgumentException("사용자는 음수를 입력할 수 없습니다");
            }
        }
    }

    public double sum() {
        double result = 0;
        for (Double each : numbers) {
            result += each;
        }

        return result;
    }
}
