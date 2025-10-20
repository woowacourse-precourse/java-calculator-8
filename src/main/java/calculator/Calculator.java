package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    public static final Pattern CUSTOM_PATTERN = Pattern.compile("^//(.)\\\\n(.*)$");
    public static final String DEFAULT_DELIMITERS = "[,:]";

    public static int calculate(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }

        String delimiters = DEFAULT_DELIMITERS;
        String numbersStr = input;

        Matcher matcher = CUSTOM_PATTERN.matcher(numbersStr);
        if (matcher.find()) {
            String customDelimiter = Pattern.quote(matcher.group(1));
            delimiters += "|" + customDelimiter;
            numbersStr = matcher.group(2);
        }

        return sumNumbers(numbersStr.split(delimiters));
    }

    private static int sumNumbers(String[] numbers) {
        int result = 0;
        for (String numStr : numbers) {
            result += Integer.parseInt(numStr);
        }
        return result;
    }
}
