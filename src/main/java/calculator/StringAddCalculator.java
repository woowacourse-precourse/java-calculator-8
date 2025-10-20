package calculator;

public class StringAddCalculator {
    private static final String LINE_SEPARATOR = "\n";
    private static final int CUSTOM_PREFIX_LENGTH = 2;

    public int add(String input) {
        if (input == null) {
            throw new IllegalArgumentException("input must not be null");
        }

        if (input.isEmpty()) {
            return 0;
        }

        if (Delimiter.hasCustomDelimiter(input)) {
            return calculateWithCustomDelimiter(input);
        }

        Numbers numbers = Numbers.from(input, Delimiter.defaultDelimiter());
        return numbers.sum();
    }

    private int calculateWithCustomDelimiter(String input) {
        int separatorIndex = input.indexOf(LINE_SEPARATOR);
        if (separatorIndex < 0) {
            throw new IllegalArgumentException("custom delimiter declaration must contain newline");
        }

        String customValue = input.substring(CUSTOM_PREFIX_LENGTH, separatorIndex);
        String numbersText = input.substring(separatorIndex + 1);
        Delimiter delimiter = Delimiter.custom(customValue);
        Numbers numbers = Numbers.from(numbersText, delimiter);
        return numbers.sum();
    }
}
