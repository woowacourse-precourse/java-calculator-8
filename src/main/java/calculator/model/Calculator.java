package calculator.model;

import java.util.regex.Pattern;

public class Calculator {
    private static final String DEFAULT_DELIMITER = "[,:]";

    public int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        if(isCustomDelimiter(input)){
            return sum(splitByCustomDelimiter(input));
        }
        return sum(splitByDefaultDelimiter(input));
    }

    private String[] splitByDefaultDelimiter(String input) {
        return input.split(DEFAULT_DELIMITER);
    }

    private boolean isCustomDelimiter(String input) {
        return input.startsWith("//");
    }

    private String[] splitByCustomDelimiter(String input) {
        String[] parts = input.split("\\\\n", 2);
        if (parts.length < 2) {
            throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
        }
        String delimiter = parts[0].substring(2);
        String numbers = parts[1];
        return numbers.split(Pattern.quote(delimiter));
    }

    private int sum(String[] numbers) {
        int total = 0;
        for (String number : numbers) {
            int parsedInt = parseValidatedInt(number);
            total += parsedInt;
        }
        return total;
    }

    private int parseValidatedInt(String number) {
        try {
            int parsedNumber = Integer.parseInt(number);
            if (parsedNumber < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
            }
            return parsedNumber;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 형식이 올바르지 않습니다: " + number);
        }
    }
}