package calculator;

import java.util.regex.Pattern;

public final class StringCalculator {

    private StringCalculator() {}

    public static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        InputParser.ParsedInput parsedInput = InputParser.parse(input);
        String numbers = parsedInput.numbers();

        if (numbers.isEmpty()) {
            return 0;
        }

        String delimiterRegex = parsedInput.hasCustomDelimiter()
            ? Pattern.quote(parsedInput.customDelimiter())
            : "[,:]";

        String[] tokens = numbers.split(delimiterRegex);
        int sum = 0;
        for (String token : tokens) {
            sum += Integer.parseInt(token);
        }
        return sum;
    }
}
