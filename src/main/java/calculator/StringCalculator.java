package calculator;

import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class StringCalculator {

    public static int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = ",|:";
        String numbers = input;
        boolean isCustomDelimiter = false;

        if (input.startsWith("//")) {
            int delimiterIndex = input.indexOf("\n");
            if (delimiterIndex == -1) {
                delimiterIndex = input.indexOf("\\n");
            }

            if (delimiterIndex == -1) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
            }

            delimiter = input.substring(2, delimiterIndex);
            numbers = input.substring(delimiterIndex + (input.charAt(delimiterIndex) == '\\' ? 2 : 1));
            isCustomDelimiter = true;
        }

        try {
            String[] tokens;

            if (isCustomDelimiter) {
                tokens = numbers.split(Pattern.quote(delimiter));
            } else {
                tokens = numbers.split(delimiter);
            }

            int sum = 0;
            for (String token : tokens) {
                token = token.trim();
                if (token.isEmpty()) continue;

                int num;
                try {
                    num = Integer.parseInt(token);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("잘못된 숫자 입력입니다: " + token);
                }

                if (num < 0) {
                    throw new IllegalArgumentException("음수는 허용되지 않습니다: " + num);
                }

                sum += num;
            }

            return sum;
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException("잘못된 구분자 입력입니다: " + delimiter);
        }
    }
}
