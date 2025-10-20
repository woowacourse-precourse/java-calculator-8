package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {
    public int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] numbers = split(input);
        int sum = 0;
        for (String num : numbers) {
            int value = Integer.parseInt(num);
            if (value < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
            }
            sum += value;
        }
        return sum;
    }

    private String[] split(String input) {
        Matcher matcher = Pattern.compile("//(.)\n(.*)").matcher(input);
        if (matcher.matches()) {
            String delimiter = matcher.group(1);
            return matcher.group(2).split(delimiter);
        }
        return input.split(",|:");
    }
}
