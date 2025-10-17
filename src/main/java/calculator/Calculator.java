package calculator;

import java.util.ArrayList;
import java.util.List;

public class Calculator {
    public Integer operate(String rawExpression) {
        if (rawExpression.isBlank()) {
            return 0;
        }
        List<Integer> numbers = ExpressionManager.parseUserInputToNumbers(rawExpression);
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
