package calculator;

import java.util.ArrayList;
import java.util.List;

public class Calculator {

    private static final String DELIMITER_REGEX = "[,:]";

    private List<String> tokenizeByDelimiters(String rawExpression) {
        return List.of(rawExpression.split(DELIMITER_REGEX));
    }

    public Integer operate(String rawExpression) {
        if (rawExpression.isBlank()) {
            return 0;
        }
        List<String> tokens = tokenizeByDelimiters(rawExpression);
        List<Integer> numbers = parseTokenToInteger(tokens);
        return calc(numbers);
    }

    private Integer calc(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    private List<Integer> parseTokenToInteger(List<String> tokens) {
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            Integer number = Integer.parseInt(token);
            numbers.add(number);
        }
        return numbers;
    }
}
