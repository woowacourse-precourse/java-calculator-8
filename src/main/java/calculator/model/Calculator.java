package calculator.model;

import java.util.regex.Pattern;

public class Calculator {
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final int CUSTOM_DELIMITER_PREFIX_LENGTH = 2;
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\\\n";
    private static final int CUSTOM_DELIMITER_PART_COUNT = 2;

    private final NumberValidator numberValidator;

    public Calculator() {
        this.numberValidator = new NumberValidator();
    }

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
        return input.startsWith(CUSTOM_DELIMITER_PREFIX);
    }

    private String[] splitByCustomDelimiter(String input) {
        String[] parts = input.split(CUSTOM_DELIMITER_SUFFIX, CUSTOM_DELIMITER_PART_COUNT);
        if (parts.length < CUSTOM_DELIMITER_PART_COUNT) {
            throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
        }
        String delimiter = parts[0].substring(CUSTOM_DELIMITER_PREFIX_LENGTH);
        String numbers = parts[1];
        return numbers.split(Pattern.quote(delimiter));
    }

    private int sum(String[] numbers) {
        int total = 0;
        for (String number : numbers) {
            int validatedNumber = numberValidator.parseAndValidate(number);
            total += validatedNumber;
        }
        return total;
    }
}