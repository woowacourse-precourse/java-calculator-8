package calculator.service;

import calculator.number.NumberConverter;
import calculator.number.SumCalculator;
import calculator.parser.DelimiterParser;
import java.util.List;

public class StringCalculator {

    private final DelimiterParser parser = new DelimiterParser();

    public int add(String input) {

        if (input == null || input.trim().isEmpty()) {
            return 0;
        }

        List<String> tokens = parser.splitAllowMixing(input);

        return SumCalculator.sum(NumberConverter.toIntList(tokens));
    }
}
