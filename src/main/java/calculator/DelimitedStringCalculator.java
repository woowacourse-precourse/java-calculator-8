package calculator;

import calculator.calculator.StringCalculator;
import calculator.delimiter.Delimiter;
import calculator.delimiter.DelimiterExtractor;
import calculator.delimiter.DelimiterSplitter;
import calculator.delimiter.Delimiters;
import java.util.List;
import java.util.Optional;

public class DelimitedStringCalculator {

    private static final int CALCULATE_TEXT_BEGIN_INDEX = 5;

    private final StringCalculator calculator;
    private final DelimiterExtractor extractor;
    private final DelimiterSplitter splitter;

    public DelimitedStringCalculator(
            final StringCalculator calculator,
            final DelimiterExtractor extractor,
            final DelimiterSplitter splitter
    ) {
        this.calculator = calculator;
        this.extractor = extractor;
        this.splitter = splitter;
    }

    public long calculate(final String text) {
        final Optional<Delimiter> optionalDelimiter = extractor.extract(text);

        if (optionalDelimiter.isPresent()) {
            final Delimiter delimiter = optionalDelimiter.get();
            return calculateByDelimiters(text.substring(CALCULATE_TEXT_BEGIN_INDEX), new Delimiters(delimiter));
        }

        return calculateByDelimiters(text, new Delimiters());
    }

    private long calculateByDelimiters(
            final String text,
            final Delimiters delimiters
    ) {
        final List<String> numbers = splitter.split(text, delimiters);

        return calculator.calculateSum(numbers);
    }
}
