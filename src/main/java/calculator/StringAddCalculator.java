package calculator;

public class StringAddCalculator {
    private static final String DEFAULT_DELIMITER = "[,:]";

    public int calculate(String input) {
        if (isNullOrEmpty(input)) {
            return 0;
        }

        return sumNumbers(input);
    }

    private boolean isNullOrEmpty(String input) {
        return input == null || input.isEmpty();
    }

    private int sumNumbers(String numString) {
        String[] tokens = numString.split(DEFAULT_DELIMITER);
        int sum = 0;

        for (String token : tokens) {
            if (!token.isEmpty()) {
                int number = parseNumber(token);
                validatePositive(number);
                sum += number;
            }
        }

        return sum;
    }

    private int parseNumber(String token) {
        try {
            return Integer.parseInt(token.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

    private void validatePositive(int number) {
        if (number < 0) {
            throw new IllegalArgumentException();
        }
    }
}
