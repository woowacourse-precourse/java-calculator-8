package calculator;

public class StringCalculator {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";
    private static final int CUSTOM_DELIMITER_SUFFIX_LENGTH = 2;

    public static int calculate(String input) {
        if (input.isEmpty()) {
            return 0;
        }
        String[] numbers;
        numbers = parse(input);

        return sum(numbers);
    }

    private static int sum(String[] numbers) {
        int sum = 0;
        for (String numberString : numbers) {
            sum += validate(numberString);
        }
        return sum;
    }

    private static String[] parse(String input) {
        if (input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return parseCustom(input);
        } else {
            return input.split(",|:");
        }
    }

    private static String[] parseCustom(String input) {

        int delimiterEndIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        if (delimiterEndIndex <= 2) {
            throw new IllegalArgumentException("커스텀 구분자가 올바르지 않습니다.");
        }

        String delimiter = input.substring(CUSTOM_DELIMITER_PREFIX.length(), delimiterEndIndex);
        String numbersString = input.substring(delimiterEndIndex + CUSTOM_DELIMITER_SUFFIX_LENGTH);
        if (numbersString.isEmpty()) {
            throw new IllegalArgumentException("숫자가 입력되지 않았습니다.");
        }

        return numbersString.split(delimiter);
    }

    private static int validate(
            String numberString) {
        try {
            int num = Integer.parseInt(numberString);
            if (num < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            return num;
        }catch (NumberFormatException e) {
            throw new IllegalArgumentException("문자는 입력할 수 없습니다.");
        }
    }
}

