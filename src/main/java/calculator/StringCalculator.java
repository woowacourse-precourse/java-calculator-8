package calculator;

import java.util.regex.Pattern;

public final class StringCalculator {

    private static final String NON_NUMERIC_TOKEN_ERROR = "숫자가 아닌 값이 포함되었습니다: %s";
    private static final String NEGATIVE_NUMBER_ERROR = "음수는 허용되지 않습니다: %s";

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
            sum += parseNumber(token);
        }
        return sum;
    }

    private static int parseNumber(String token) {
        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException(String.format(NON_NUMERIC_TOKEN_ERROR, token));
        }

        if (token.startsWith("-")) {
            throw new IllegalArgumentException(String.format(NEGATIVE_NUMBER_ERROR, token));
        }

        for (char ch : token.toCharArray()) {
            if (!Character.isDigit(ch)) {
                throw new IllegalArgumentException(String.format(NON_NUMERIC_TOKEN_ERROR, token));
            }
        }

        return Integer.parseInt(token);
    }
}
