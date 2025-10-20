package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {
    private static final String DEFAULT_DELIMITER = ",|:";

    public static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = DEFAULT_DELIMITER;
        String numbers = input;

        // 커스텀 구분자 형식 처리: //;\n1;2;3
        if (input.startsWith("//")) {
            Matcher matcher = Pattern.compile("//(.)\\\\n(.*)").matcher(input);
            if (matcher.matches()) {
                delimiter = matcher.group(1);
                numbers = matcher.group(2);
            } else {
                // 실제 줄바꿈(\n)으로 입력된 경우 대응
                matcher = Pattern.compile("//(.)\n(.*)").matcher(input);
                if (matcher.matches()) {
                    delimiter = matcher.group(1);
                    numbers = matcher.group(2);
                } else {
                    throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
                }
            }
        }

        String[] tokens = numbers.split(delimiter);
        int sum = 0;

        for (String token : tokens) {
            if (!token.isEmpty()) {
                int number = toPositiveNumber(token);
                sum += number;
            }
        }

        return sum;
    }

    private static int toPositiveNumber(String token) {
        try {
            int number = Integer.parseInt(token);
            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
        }
    }
}
