package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {

    public int add(String input) {

        if (input == null || input.isBlank()) {
            return 0;
        }

        String[] numbers = split(input);
        return sum(numbers);
    }

    private String[] split(String input) {

        Matcher matcher = Pattern.compile("//(.)\\\\n(.*)").matcher(input);
        if (matcher.find()) {
            String customDelimiter = matcher.group(1);
            String numbers = matcher.group(2);

            return numbers.split(Pattern.quote(customDelimiter));
        }

        return input.split("[,:]");
    }

    private int sum(String[] numbers) {
        int sum = 0;
        for (String numberStr : numbers) {

            int number;

            try {
                number = Integer.parseInt(numberStr);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
            }

            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다.");
            }

            sum += number;
        }
        return sum;
    }
}
