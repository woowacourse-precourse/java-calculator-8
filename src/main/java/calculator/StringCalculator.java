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
        String delimiterPattern = DEFAULT_DELIMITERS;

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
}
