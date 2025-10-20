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

        try {
            return sumNumbers(numbersStr.split(delimiters));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("입력한 문자열은 구분자와 양수로 구성되어야한다", e);
        }
    }

    private static int sumNumbers(String[] numbers) {
        int result = 0;
        for (String numStr : numbers) {
            int num = Integer.parseInt(numStr);
            if (num <= 0) {
                throw new IllegalArgumentException("입력한 숫자는 양수이어야 한다");
            }
            result += Integer.parseInt(numStr);
        }
        return result;
    }
}
