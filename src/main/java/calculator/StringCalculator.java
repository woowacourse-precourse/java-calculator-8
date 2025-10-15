package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {

    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\n(.*)");

    public int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        input = input.replace("\\n", "\n");

        String delimiter = DEFAULT_DELIMITER;
        String numberString = input;

        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (matcher.find()) {
            delimiter = Pattern.quote(matcher.group(1));
            numberString = matcher.group(2);
        }

        String[] numbers = numberString.split(delimiter, -1);
        return sum(numbers);
    }

    private int sum(String[] numbers) {
        int result = 0;
        for (String number : numbers) {
            int num = parseNumber(number.trim());
            validatePositive(num);
            try {
                result = Math.addExact(result, num);
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("합계가 Integer 범위를 초과했습니다");
            }
        }
        return result;
    }

    private int parseNumber(String number) {
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + number);
        }
    }

    private void validatePositive(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("음수 또는 0은 입력할 수 없습니다: " + number);
        }
    }
}
