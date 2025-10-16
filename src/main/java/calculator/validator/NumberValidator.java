package calculator.validator;

import java.util.List;

public final class NumberValidator {
    
    private static final int MINIMUM_VALID_NUMBER = 1;
    
    private NumberValidator() {}

    public static void validateNumericFormats(String[] values) {
        for (String value : values) {
            validateNumericFormat(value);
        }
    }

    public static void validatePositive(List<Integer> numbers) {
        if (numbers.stream().anyMatch(num -> num < MINIMUM_VALID_NUMBER)) {
            throw new IllegalArgumentException();
        }
    }

    private static void validateNumericFormat(String value) {
        try {
            Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
