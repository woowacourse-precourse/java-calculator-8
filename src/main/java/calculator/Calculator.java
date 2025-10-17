package calculator;

public class Calculator {
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_PREFIX = "//";
    private static final String CUSTOM_SUFFIX = "\\n";
    private static final int CUSTOM_HEADER_LENGTH = 5;
    private static final int CUSTOM_DELIMITER_INDEX = 2;

    public int run(String input) {
        String delimiter = DEFAULT_DELIMITER;
        String targetInput = input;

        if (hasCustomDelimiter(input)) {
            char customDelimiter = extractCustomDelimiter(input);
            Validator.validateNotBasicDelimiter(customDelimiter);
            delimiter = buildDelimiterPattern(customDelimiter);
            targetInput = removeCustomDelimiterHeader(input);
            Validator.validateCorrectInput(targetInput, customDelimiter);
        } else {
            Validator.validateCorrectInput(targetInput);
        }

        String[] numbers = targetInput.split(delimiter);
        Validator.validateNumberFormat(numbers);

        return sum(parseToInt(numbers));
    }

    private char extractCustomDelimiter(String input) {
        return input.charAt(CUSTOM_DELIMITER_INDEX);
    }

    private boolean hasCustomDelimiter(String input) {
        if (input.length() < CUSTOM_HEADER_LENGTH) {
            return false;
        }
        String header = input.substring(0, CUSTOM_HEADER_LENGTH);
        return header.startsWith(CUSTOM_PREFIX) && header.endsWith(CUSTOM_SUFFIX);
    }

    private String buildDelimiterPattern(char customDelimiter) {
        return DEFAULT_DELIMITER + "|" + customDelimiter;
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
                    throw new IllegalArgumentException("입력은 int 범위를 초과할 수 없습니다.");
                }
            }
        }

        return intNumbers;
    }

    private int sum(int[] intNumbers) {
        int sum = 0;
        for (int number : intNumbers) {
            try{
                sum = Math.addExact(sum, number);
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("합계가 int 범위를 초과하였습니다.");
            }
        }

        return sum;
    }
}
