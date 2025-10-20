package calculator;

import java.util.Arrays;
import java.util.List;

public class StringCalculator {
    private static final List<String> DEFAULT_DELIMITERS = Arrays.asList(",", ":");

    public int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        NumberExtractor extractor = new NumberExtractor();
        List<Integer> numbers = extractor.splitToNumbers(input, DEFAULT_DELIMITERS);

        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }
}