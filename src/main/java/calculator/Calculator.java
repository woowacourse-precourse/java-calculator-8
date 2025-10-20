package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    public static final Pattern CUSTOM_PATTERN = Pattern.compile("^//(.)\\\\n(.*)$");
    public static String delimiters = "[,:]|";

    public static int calculate(String input) {
        int result = 0;
        if (input == null || input.isBlank()) {
            return result;
        }

        String numbersStr = input;
        Matcher matcher = CUSTOM_PATTERN.matcher(numbersStr);
        if (matcher.find()) {
            String customDelimiter = Pattern.quote(matcher.group(1));
            numbersStr = matcher.group(2);
            delimiters = delimiters + customDelimiter;
        }

        String[] numbers = numbersStr.split(delimiters);
        for (String numStr : numbers) {
            result += Integer.parseInt(numStr);
        }
        return result;
    }
}
