package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {
    private static final Pattern CUSTOM = Pattern.compile("^//(.)\\n(.*)$");
    private static final String sep = "[,:]";

    public static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }
        input = input.replace("\\n", "\n");

        Matcher matcher = CUSTOM.matcher(input);
        String numbers = input;
        String separator = sep;

        if (matcher.matches()) {
            separator = sep + "|" + Pattern.quote(matcher.group(1));
            numbers = matcher.group(2);
        }

        String[] separatedNumbers = numbers.split(separator);
        int sum = 0;
        for (String sepN : separatedNumbers) {
            int number = parseNumber(sepN);
            sum += number;
        }
        return sum;
    }

    public static int parseNumber(String sepN) {
            try {
                int number = Integer.parseInt(sepN.trim());
                if (number < 0) {
                    throw new IllegalArgumentException("음수는 입력이 불가능");
                }
                return number;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자만 입력 가능");
            }
        }
    }