package calculator;

import java.util.List;

public final class StringCalculator {

    private StringCalculator() {}

    public static int calculate(String input) {
        if (input.isEmpty()) {
            return 0;
        }

        InputParser.ParsedInput parsedInput = InputParser.parse(input);
        List<String> tokens = Tokenizer.tokenize(parsedInput);

        if (tokens.isEmpty()) {
            return 0;
        }

        List<Integer> numbers = NumberParser.parse(tokens);
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }
}
