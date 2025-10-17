package calculator.service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class NumberSeparator {

    private static final String DEFAULT_DELIMITERS = ",|:";

    public List<Integer> separateNumbers(String input, String customDelimiter) {
        List<Integer> numbers = new ArrayList<>();

        String regex = DEFAULT_DELIMITERS;
        if (customDelimiter != null && !customDelimiter.isEmpty()) {
            regex += "|" + Pattern.quote(customDelimiter);
        }

        String[] split = input.split(regex);

        for (String value : split) {
            validateToken(value);
            int num = parsePositiveInt(value);
            numbers.add(num);
        }

        return numbers;
    }

    private void validateToken(String value) {
        if (value.isBlank()) {
            throw new IllegalArgumentException("잘못된 입력입니다. 구분자 사이에 값이 없습니다.");
        }

        if (!value.matches("^[0-9]+$") && !value.startsWith("-")) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + value);
        }
    }

    private int parsePositiveInt(String value) {
        try {
            int num = Integer.parseInt(value);
            if (num < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + num);
            }
            return num;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + value);
        }
    }
}
