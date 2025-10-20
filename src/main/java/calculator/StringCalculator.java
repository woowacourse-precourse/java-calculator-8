package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {

    public static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = ",|:";

        Matcher matcher = Pattern.compile("//(.)\\\\n(.*)").matcher(input);
        if (matcher.matches()) {
            delimiter = matcher.group(1);
            input = matcher.group(2);
        } else if (input.startsWith("//")) {
            throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
        }

        String[] numbers = input.split(delimiter);
        int sum = 0;
        for (String number : numbers) {
            int parsedNumber = Integer.parseInt(number.trim());
            if (parsedNumber < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다. : " + number);
            }
            sum += parsedNumber;
        }

        return sum;
    }
}