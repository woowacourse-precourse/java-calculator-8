package calculator;

import calculator.parser.DelimiterInfo;
import calculator.parser.DelimiterParser;
import calculator.parser.NumberValidator;
import calculator.parser.SplitNumbers;
import java.util.List;

public class StringCalculator implements DigitSum {

    private final DelimiterParser delimiterParser;
    private final NumberValidator numberValidator;
    private final SplitNumbers splitNumbers;

    public StringCalculator() {
        this.delimiterParser = new DelimiterParser();
        this.numberValidator = new NumberValidator();
        this.splitNumbers = new SplitNumbers();
    }

    @Override
    public int sum(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        DelimiterInfo parseOfDelimiter = delimiterParser.parse(input);
        List<String> numbers = splitNumbers.split(parseOfDelimiter.numbers(), parseOfDelimiter.delimiter());

        return numbers.stream()
                .mapToInt(numberValidator::validate)
                .sum();
    }

}
