package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {
    private static final String DEFAULT_DELIMITER = ",|:";
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\n(.*)", Pattern.DOTALL);

    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = DEFAULT_DELIMITER;
        String numbersString = input;

        if (input.startsWith("//")) {
            String processed = input.replace("\\n", "\n");
            Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(processed);
            if (matcher.find()) {
                delimiter = Pattern.quote(matcher.group(1));
                numbersString = matcher.group(2);
            }
        }

        if (numbersString.isEmpty()) {
            return 0;
        }

        String[] tokens = split(numbersString, delimiter);
        return sum(tokens);
    }

    private String[] split(String input, String delimiter) {
        return input.split(delimiter);
    }

    private int sum(String[] numbers) {
        int result = 0;
        for (String number : numbers) {
            if (!number.isEmpty()) {
                result += parsePositiveNumber(number);
            }
        }
        return result;
    }

    private int parsePositiveNumber(String token) {
        try {
            int value = Integer.parseInt(token);
            if (value < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 입력되었습니다.");
        }
    }
}