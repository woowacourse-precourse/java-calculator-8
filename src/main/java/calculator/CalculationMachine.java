package calculator;

import java.util.List;

public class CalculationMachine {

    private final WordParser wordParser;

    public CalculationMachine(WordParser wordParser) {
        this.wordParser = wordParser;
    }

    public String calculate(String input) {
        List<Integer> numbers = wordParser.parserBySeparators(input);
        boolean hasNonPositiveNumber = numbers.stream().anyMatch(n -> n <= 0);
        if (hasNonPositiveNumber) {
            throw new IllegalArgumentException("양수 값만 계산할 수 있습니다");
        }
        int sum = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
        return String.valueOf(sum);
    }
}