package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class StringCalculator {
    private static final List<String> DEFAULT_DELIMITERS = Arrays.asList(",", ":");

    public int add(String input) {
        DelimiterParser parser = new DelimiterParser();
        Map.Entry<List<String>, String> parsed = parser.parse(input);

        List<String> delimiters = parsed.getKey();
        String numbersPart = parsed.getValue();

        InputValidator.validate(numbersPart, delimiters);

        List<Integer> numbers = new NumberExtractor().splitToNumbers(numbersPart, delimiters);
        return numbers.stream().mapToInt(Integer::intValue).sum();
    }
}