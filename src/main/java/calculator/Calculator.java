package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {
    private static final Pattern CUSTOM_PATTERN =
            Pattern.compile("^//(?<sep>.+)\\n(?<numbers>.*)$");
    private static final String DEFAULT_PATTERN = "[,:]";
    public static int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        InputType inputStr  = checkInputType(input); // custom 인지 default 인지 구분해서 sep,num 인 InputType 반환
        String[] values = filter(inputStr); // 검사전 값들

        int sum = 0;
        for (String value : values) {
            validate(value); // 유효성 검사
            int num = Integer.parseInt(value);
            if (num < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
            }
            sum += num;
        }
        return sum;
    }
    private static InputType checkInputType(String input) {
        Matcher m = CUSTOM_PATTERN.matcher(input);
        if (m.matches()) {
            String rawSep = m.group("sep");
            String ignore = Pattern.quote(rawSep);
            return new InputType(ignore, m.group("numbers"));
        }
        return new InputType(DEFAULT_PATTERN, input);
    }
    private static String[] filter(InputType str) {
        String regex = DEFAULT_PATTERN;
        if (!str.sep.equals(DEFAULT_PATTERN)) {
            regex = DEFAULT_PATTERN + "|" + str.sep;
        }
        return str.numbers.split(regex, -1);
    }
    private static void validate(String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("비어 있는 숫자 토큰이 있습니다.");
        }
        if (!value.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException("숫자가 아닌 값 발견: " + value);
        }
    }
    private static final class InputType {
        final String sep;
        final String numbers;
        InputType(String sep, String numbers) {
            this.sep = sep;
            this.numbers = numbers;
        }
    }

}
