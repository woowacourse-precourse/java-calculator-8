package calculator.service;

import calculator.domain.DelimiterInfo;
import calculator.domain.DelimiterParser;
import calculator.domain.NumberValidator;
import calculator.domain.SplitNumbers;
import java.util.List;

public class StringCalculator implements DigitSum {

    private final DelimiterParser delimiterParser;
    private final NumberValidator numberValidator;
    private final SplitNumbers splitNumbers;

    public StringCalculator(DelimiterParser delimiterParser, NumberValidator numberValidator,
                            SplitNumbers splitNumbers) {
        this.delimiterParser = delimiterParser;
        this.numberValidator = numberValidator;
        this.splitNumbers = splitNumbers;
    }

    @Override
    public int sum(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        DelimiterInfo parseOfDelimiter = delimiterParser.parse(input);
        String numbersPart = parseOfDelimiter.numbers();

        List<String> numbers = splitNumbers.split(numbersPart, parseOfDelimiter.delimiter());

        return numbers.stream()
                .mapToInt(numberValidator::validate)
                .sum();
    }

}
