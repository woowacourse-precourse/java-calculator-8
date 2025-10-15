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
            System.out.println("커스텀:" + customDelimiter);

            return matcher.group(2).split(customDelimiter);
        }

        return text.split("[,:]");
    }

    private static long sum(String[] numbers) {
        return Arrays.stream(numbers)
                .mapToLong(Long::parseLong)
                .sum();
    }
}
