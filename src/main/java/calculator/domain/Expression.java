package calculator.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

public class Expression {

    private static final String DEFAULT_DELIMITER = ",|:";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";
    private static final int CUSTOM_DELIMITER_INDEX = 2;
    private static final int CUSTOM_BODY_START_INDEX = 5;

    private final List<Integer> numbers;

    private Expression(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public static Expression parse(String rawString) {
        if (rawString == null || rawString.isEmpty()) {
            return new Expression(Collections.emptyList());
        }
        
        String delimiter = DEFAULT_DELIMITER;
        String body = rawString;
        
        if (hasCustomDelimiter(rawString)) {
            char customDelimiter = rawString.charAt(CUSTOM_DELIMITER_INDEX);
            body = rawString.substring(CUSTOM_BODY_START_INDEX);
            delimiter = DEFAULT_DELIMITER + "|" + Pattern.quote(String.valueOf(customDelimiter));
        }
        
        List<Integer> numbers = parseNumbers(body, delimiter);
        return new Expression(numbers);
    }

    private static boolean hasCustomDelimiter(String rawString) {
        return rawString.length() >= CUSTOM_BODY_START_INDEX
            && rawString.startsWith(CUSTOM_DELIMITER_PREFIX) 
            && rawString.indexOf(CUSTOM_DELIMITER_SUFFIX) == CUSTOM_DELIMITER_INDEX + 1;
    }

    public int calculate() {
        return numbers.stream()
                .mapToInt(i -> i)
                .sum();
    }

    private static List<Integer> parseNumbers(String body, String delimiter) {
        String[] tokens = body.split(delimiter);
        List<Integer> numbers = new ArrayList<>();
        
        for (String token : tokens) {
            int number = parseNumber(token);
            validatePositive(number);
            numbers.add(number);
        }
        
        return numbers;
    }

    private static int parseNumber(String token) {
        try {
            return Integer.parseInt(token.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
        }
    }

    private static void validatePositive(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }
    }
}
