package calculator;

import java.util.List;

public final class DelimitedStringCalculator {

    private final StringCalculator calculator;
    private final DelimiterSplitter splitter;

    public DelimitedStringCalculator(
            final StringCalculator calculator,
            final DelimiterSplitter splitter
    ) {
        this.calculator = calculator;
        this.splitter = splitter;
    }

    public long calculateSum(
            final String text,
            final Delimiters delimiters
    ) {
        final List<String> numbers = splitter.split(text, delimiters);

        return calculator.calculateSum(numbers);
    }
}
