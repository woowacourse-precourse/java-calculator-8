package calculator.domain;

import calculator.exception.ErrorMessage;

public class StringCalculator {

    private final DelimiterParser parser;

    public StringCalculator() {
        this.parser = new DelimiterParser();
    }

    public int calculate(String input) {
        String[] tokens = parser.parse(input);

        if (tokens.length == 0) {
            return 0;
        }

        return sum(tokens);
    }

    private int sum(String[] tokens) {
        int result = 0;
        for (String token : tokens) {
            int number = convertToNumber(token.trim());
            validatePositive(number);
            result += number;
        }
        return result;
    }

    private int convertToNumber(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.NOT_A_NUMBER + str);
        }

    }

    private void validatePositive(int number) {
        if (number < 0) {
            throw new IllegalArgumentException(ErrorMessage.NEGATIVE_NUMBER + number);
        }
    }
}
