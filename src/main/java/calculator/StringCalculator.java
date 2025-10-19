package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {
    private static final String DEFAULT_DELIMITERS = ",|:";

    public static int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String numbers = input;
        String customDelimiter = null;

        if (numbers.startsWith("//")) {
            Matcher matcher = Pattern.compile("//(.)\\\\n(.*)").matcher(numbers);
            if (!matcher.matches()) {
                throw new IllegalArgumentException();
            }
            customDelimiter = matcher.group(1);
            numbers = matcher.group(2);
        }

        String delimiterPattern = DEFAULT_DELIMITERS;
        if (customDelimiter != null) {
            delimiterPattern += "|" + Pattern.quote(customDelimiter);
        }

        String[] tokens = numbers.split(delimiterPattern);
        int sum = 0;

        for (String token : tokens) {
            if (token.isEmpty()) {
                throw new IllegalArgumentException();
            }
            int number = parsePositiveInt(token);
            sum += number;
        }

        return sum;
    }

    private static int parsePositiveInt(String s) {
        int value;
        try {
            value = Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }

        if (value < 0) {
            throw new IllegalArgumentException();
        }
        return value;
    }
}

