package calculator;

public class StringCalculator {
    private final InputValidator validator;
    private final DelimiterParser parser;
    private final Calculator calculator;

    public StringCalculator() {
        this.validator = new InputValidator();
        this.parser = new DelimiterParser();
        this.calculator = new Calculator();
    }

    public int calculate(String input) {
        validator.validate(input);

        if (input.isEmpty()) {
            return 0;
        }

        if (parser.hasCustomDelimiter(input)) {
            validator.validateCustomDelimiterFormat(input);
            return calculateWithCustomDelimiter(input);
        }

        if (input.contains(",") || input.contains(":")) {
            String[] numbers = parser.splitByDefaultDelimiters(input);
            return calculator.sum(numbers);
        }

        return Integer.parseInt(input);
    }

    private int calculateWithCustomDelimiter(String input) {
        String customDelimiter = parser.extractCustomDelimiter(input);
        String numbersText = parser.extractNumbers(input);
        String[] numbers = parser.splitByCustomDelimiter(numbersText, customDelimiter);
        return calculator.sum(numbers);
    }
}