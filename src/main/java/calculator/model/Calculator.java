package calculator.model;

public class Calculator {
    private final StringParser stringParser;
    private final NumberValidator numberValidator;

    public Calculator() {
        this.stringParser = new StringParser();
        this.numberValidator = new NumberValidator();
    }

    public int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        String[] numbers = stringParser.parse(input);
        return sum(numbers);
    }

    private int sum(String[] numbers) {
        int total = 0;
        for (String number : numbers) {
            int validatedNumber = numberValidator.parseAndValidate(number.trim());
            total += validatedNumber;
        }
        return total;
    }
}