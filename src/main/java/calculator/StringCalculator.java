package calculator;

import java.util.List;

public class StringCalculator {

    private final DelimiterParser delimiterParser = new DelimiterParser();
    private final InputValidator validator = new InputValidator();
    private final NumberExtractor numberExtractor = new NumberExtractor();

    public int calculate(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("문자를 입력하세요.");
        }

        String delimiter = delimiterParser.parseDelimiter(input);
        String numbersPart = delimiterParser.extractNumbersPart(input);

        List<Integer> numbers = numberExtractor.extractNumbers(numbersPart, delimiter);
        validator.validateNumbers(numbers);

        return numbers.stream().mapToInt(Integer::intValue).sum();
    }
}
