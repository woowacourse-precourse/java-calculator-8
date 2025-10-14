package calculator;

import java.util.regex.Pattern;

public class StringCalculator implements DigitSum {
    public static final String INVALID_CUSTOM_FORMAT = "잘못된 커스텀 구분자 형식입니다.";
    public static final String INVALID_NUMBER_FORMAT = "유효하지 않은 형식입니다.";
    public static final String NEGATIVE_NUMBER_NOT_ALLOWED = "음수는 입력할 수 없습니다.";

    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_PREFIX = "//";
    private static final String CUSTOM_SUFFIX = "\n";


    @Override
    public int sum(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        return calculateSum(input);
    }

    private int calculateSum(String input) {
        String delimiter = DEFAULT_DELIMITER;
        String numbers = input;

        if (input.startsWith(CUSTOM_PREFIX)) {
            int customEndIndex = input.indexOf(CUSTOM_SUFFIX);

            if (customEndIndex == -1) {
                throw new IllegalArgumentException(INVALID_CUSTOM_FORMAT);
            }

            String customPart = input.substring(CUSTOM_PREFIX.length(), customEndIndex);

            if (customPart.isEmpty()) {
                throw new IllegalArgumentException(INVALID_CUSTOM_FORMAT);
            }

            char firstChar = customPart.charAt(0);
            delimiter = DEFAULT_DELIMITER + "|" + Pattern.quote(String.valueOf(firstChar));
            numbers = input.substring(customEndIndex + CUSTOM_SUFFIX.length());
        }

        return sumSplitNumbers(numbers, delimiter);
    }

    private static int sumSplitNumbers(String numbers, String delimiter) {
        String[] split = numbers.split(delimiter);

        int sum = 0;
        for (String s : split) {
            if (!s.isEmpty()) {
                sum += parseAndValidateNumber(s);
            }
        }
        return sum;
    }

    private static int parseAndValidateNumber(String numStr) {
        int num;
        try {
            num = Integer.parseInt(numStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_NUMBER_FORMAT);
        }

        if (num < 0) {
            throw new IllegalArgumentException(NEGATIVE_NUMBER_NOT_ALLOWED);
        }
        return num;
    }
}
