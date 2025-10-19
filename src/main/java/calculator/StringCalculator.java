package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {
    private static final Pattern CUSTOM = Pattern.compile("^//(.)\\n(.*)$");
    private static final String sep = "[,:]";

    public static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }
        Matcher matcher = CUSTOM.matcher(input);
        String numbers = input;
        String separator = sep;

        if (matcher.matches()) {
            separator = matcher.group(1);
            numbers = matcher.group(2);
        }

        String[] sepNs = numbers.split(separator);
        int sum = 0;
        for (String sepN : sepNs) {
            int number = parseNumber(sepN);
            sum += number;
        }
        return sum;
    }

    public static int parseNumber(String sepN) {

        return 0;
    }

}