package calculator;

public class StringCalculator {

    private final InputValidator validator;

    public StringCalculator() {
        this.validator = new InputValidator();
    }

    public int calculate(DelimiterParser.ParsedInput parsed) {
        String[] numbers = parsed.numbersText().split(parsed.delimiter());

        validator.validate(numbers);

        return sum(numbers);
    }

    private int sum(String[] numbers) {
        int result = 0;
        for (String number : numbers) {
            result += Integer.parseInt(number);
        }
        return result;
    }
}
