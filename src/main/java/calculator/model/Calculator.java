package calculator.model;

public class Calculator {
    private static final String DEFAULT_DELIMITER = "[,:]";

    public int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        return sum(splitByDefaultDelimiter(input));
    }

    private String[] splitByDefaultDelimiter(String input) {
        return input.split(DEFAULT_DELIMITER);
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