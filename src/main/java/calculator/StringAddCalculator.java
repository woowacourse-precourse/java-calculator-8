package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringAddCalculator {

    private static final String DEFUALT_DELIMITERS = ",|:";

    public static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] tokens = split(input);
        return sum(tokens);
    }

    private static String[] split(String input) {
        Matcher matcher = Pattern.compile("//(.*)\\\\n(.*)").matcher(input);
        if (matcher.matches()) {
            String customDelimiter = matcher.group(1);
            String numbers = matcher.group(2);
            return numbers.split(customDelimiter);
        }
        return input.split(DEFUALT_DELIMITERS);
    }

    private static int sum(String[] tokens) {
        int sum = 0;
        for (String token : tokens) {
            int number = parseNumber(token);
            sum += number;
        }
        return sum;
    }

    private static int parseNumber(String token) {
        if (!InputValidator.isNumeric(token)) {
            throw new IllegalArgumentException("잘못된 입력값이 포함되어 있습니다.");
        }

        int number = Integer.parseInt(token);
        if (number < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + token);
        }
        return number;
    }

}
