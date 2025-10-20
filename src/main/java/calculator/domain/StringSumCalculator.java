package calculator.domain;

public class StringSumCalculator {

    public static int add(String input) {
        if (input.isEmpty()) {
            return 0;
        }

        StringParser parser = new StringParser();
        int[] numbers = parser.parse(input);

        Calculator calculator = new Calculator();
        return calculator.sum(numbers);
    }
}
