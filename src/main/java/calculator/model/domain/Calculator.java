package calculator.model.domain;

import static calculator.util.Errors.ERROR_INVALID_NUMBER;
import static calculator.util.Errors.ERROR_NEGATIVE_NUMBER;

import java.util.List;

public class Calculator {

    public int sum(List<String> numbers) {
        validateNumbers(numbers);
        return numbers.stream()
                .mapToInt(Integer::parseInt)
                .sum();
    }

    private void validateNumbers(List<String> numbers) {
        for (String number : numbers) {
            int num;
            try {
                num = Integer.parseInt(number);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(ERROR_INVALID_NUMBER.getMessage());
            }
            if (num < 0) {
                throw new IllegalArgumentException(ERROR_NEGATIVE_NUMBER.getMessage());
            }
        }
    }
}
