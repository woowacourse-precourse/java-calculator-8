package calculator.model;

public class NumberCalculator {

    private NumberList numbers;

    public static int calculateResult(NumberList numbers) {
        return numbers.stream()
            .mapToInt(Integer::intValue)
            .sum();
    }
}
