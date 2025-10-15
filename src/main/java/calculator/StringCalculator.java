package calculator;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {

    public static long splitAndSum(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        String[] numbers = customSplit(text);

        return sum(numbers);
    }

    private static String[] customSplit(String text) {
        Matcher matcher = Pattern.compile("//(.)\\\\n(.*)").matcher(text);

        if (matcher.find()) {
            String customDelimiter = matcher.group(1);

            return matcher.group(2).split(customDelimiter);
        }

        return text.split("[,:]");
    }

    private static long sum(String[] numbers) {
        return Arrays.stream(numbers)
                .mapToLong(StringCalculator::toPositiveLong)
                .sum();
    }

    private static long toPositiveLong(String numberStr) {
        long number;

        try {
            number = Long.parseLong(numberStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 형식이 올바르지 않습니다.");
        }

        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }

        return number;
    }
}
