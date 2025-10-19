package calculator.model.service;

import java.util.ArrayList;
import java.util.List;

public class CalculatorService {

    public int calculate(String input) {
        if (isNullOrEmpty(input)) {
            return 0;
        }

        List<String> numbers = parseNumbers(input);
        return 0;
    }

    private boolean isNullOrEmpty(String str) {
        return str == null || str.isEmpty();
    }

    private List<String> parseNumbers(String input) {
        List<String> numbers = new ArrayList<>();
        StringBuilder currentNumber = new StringBuilder();

        for (char ch : input.toCharArray()) {
            if (ch == ',' || ch == ':') {
                if (!currentNumber.isEmpty()) {
                    numbers.add(currentNumber.toString());
                    currentNumber.setLength(0);
                }
            } else {
                currentNumber.append(ch);
            }
        }

        if (!currentNumber.isEmpty()) {
            numbers.add(currentNumber.toString());
        }

        return numbers;
    }
}
