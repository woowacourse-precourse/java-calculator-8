package calculator.domain.calculate;

import static calculator.exception.error.ErrorMessage.NEGATIVE_NUMBER_NOT_ALLOWED;

import java.util.List;

public class Adder implements Calculable {

    @Override
    public int calculate(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }

        validateNoNegativeNumbers(numbers);

        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    private void validateNoNegativeNumbers(List<Integer> numbers) {
        if (numbers.stream().anyMatch(number -> number < 0)) {
            throw new IllegalArgumentException(NEGATIVE_NUMBER_NOT_ALLOWED.getMessage());
        }
    }
}
