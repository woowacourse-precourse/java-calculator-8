package calculator.domain;

import java.util.List;

public class Calculator {

    public int calculate(final String input) {
        if (input.isBlank()) {
            return 0;
        }

        final Delimiter delimiter = new Delimiter(input);
        final List<String> numbers = delimiter.parseNumbers();

        if (numbers.isEmpty()) {
            return 0;
        }

        final PositiveNumbers positiveNumbers = new PositiveNumbers(numbers);
        return positiveNumbers.sum();
    }
}
