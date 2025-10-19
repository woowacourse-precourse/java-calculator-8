package calculator;

import java.util.regex.Pattern;

public class StringAddCalculator {
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";

    public int calculate(String input) {
        if (isNullOrEmpty(input)) {
            return 0;
        }

        if (hasCustomDelimiter(input)) {
            return calculateWithCustomDelimiter(input);
        }

        return sumNumbers(input, DEFAULT_DELIMITER);
    }

    private boolean isNullOrEmpty(String input) {
        return input == null || input.isEmpty();
    }

    private boolean hasCustomDelimiter(String input) {
        return input.startsWith(CUSTOM_DELIMITER_PREFIX);
    }

    private int calculateWithCustomDelimiter(String input) {
        int delimiterEndIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        validateCustomDelimiterFormat(delimiterEndIndex);

        String customDelimiter = input.substring(CUSTOM_DELIMITER_PREFIX.length(), delimiterEndIndex);
        String numberString = input.substring(delimiterEndIndex + CUSTOM_DELIMITER_SUFFIX.length());

        return sumNumbers(numberString, Pattern.quote(customDelimiter));
    }

    private void validateCustomDelimiterFormat(int delimiterEndIndex) {
        if (delimiterEndIndex == -1) {
            throw new IllegalArgumentException();
        }
    }

    private int sumNumbers(String numString, String delimiter) {
        String[] tokens = numString.split(delimiter);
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
