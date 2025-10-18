package calculator;

public class Calculator {
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_PREFIX = "//";
    private static final String CUSTOM_SUFFIX = "\\n";
    private static final int CUSTOM_HEADER_LENGTH = 5;
    private static final int CUSTOM_DELIMITER_INDEX = 2;
    private static final char REPLACE_DELIMITER = ',';

    public int run(String input) {
        String targetInput = input;

        if (hasCustomDelimiter(input)) {
            char customDelimiter = extractCustomDelimiter(input);
            Validator.validateNotBasicDelimiter(customDelimiter);
            targetInput = removeCustomDelimiterHeader(input);
            targetInput = targetInput.replace(customDelimiter, REPLACE_DELIMITER);
            }

        Validator.validateCorrectInput(targetInput);
        String[] numbers = targetInput.split(DEFAULT_DELIMITER);
        Validator.validateNumberFormat(numbers);

        return sumNumbers(parseToInt(numbers));
    }

    private boolean hasCustomDelimiter(String input) {
        if (input.length() < CUSTOM_HEADER_LENGTH) {
            return false;
        }
        String header = input.substring(0, CUSTOM_HEADER_LENGTH);
        return header.startsWith(CUSTOM_PREFIX) && header.endsWith(CUSTOM_SUFFIX);
    }

    private char extractCustomDelimiter(String input) {
        return input.charAt(CUSTOM_DELIMITER_INDEX);
    }

    private String removeCustomDelimiterHeader(String input) {
        return input.substring(CUSTOM_HEADER_LENGTH);
    }

    private int[] parseToInt(String[] numbers) {
        int[] intNumbers = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            if (!numbers[i].isEmpty()) {
                try {
                    intNumbers[i] = Integer.parseInt(numbers[i]);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(ExceptionMessage.INPUT_OVERFLOW);
                }
            }
        }

        return intNumbers;
    }

    private int sumNumbers(int[] intNumbers) {
        int sum = 0;
        for (int number : intNumbers) {
            try{
                sum = Math.addExact(sum, number);
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException(ExceptionMessage.SUM_OVERFLOW);
            }
        }

        return sum;
    }
}
