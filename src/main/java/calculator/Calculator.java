package calculator;

public class Calculator {
    private static final String DEFAULT_DELIMITER = "[,:]";

    public int run(String input) {
        Validator.validateCorrectInput(input);
        String[] numbers = input.split(DEFAULT_DELIMITER);
        Validator.validateNumberFormat(numbers);
        return parseAndSum(numbers);
    }

    private int parseAndSum(String[] numbers) {
        int sum = 0;
        for (String number : numbers) {
            if (!number.isEmpty()) {
                sum += Integer.parseInt(number);
            }
        }
        return sum;
    }
}
