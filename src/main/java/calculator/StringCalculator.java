package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {
    public static int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

       
        Matcher matcher = Pattern.compile("//(.)\\\\n(.*)|//(.)\\n(.*)").matcher(input);
        String delimiter = "[,:]";
        String numbers = input;

        if (matcher.matches()) {
            
            String custom = matcher.group(1) != null ? matcher.group(1) : matcher.group(3);
            delimiter = "[,:" + Pattern.quote(custom) + "]";
            numbers = matcher.group(2) != null ? matcher.group(2) : matcher.group(4);
        }

        String[] tokens = numbers.split(delimiter);
        int sum = 0;
        for (String token : tokens) {
            int num = parsePositiveNumber(token);
            sum += num;
        }

        return sum;
    }

    private static int parsePositiveNumber(String token) {
        try {
            int num = Integer.parseInt(token.trim());
            if (num < 0) throw new IllegalArgumentException("음수는 허용되지 않습니다.");
            return num;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("잘못된 입력: " + token);
        }
    }
}
