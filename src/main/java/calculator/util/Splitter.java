package calculator.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Splitter {
    private static final String NUMBER_FORMAT_ERROR_MESSAGE = "구분된 값에 숫자가 아닌 값이 포함되어 있습니다.";
    private static final String NOT_POSITIVE_ERROR_MESSAGE = "양수가 아닌 값이 존재합니다.";
    private static final String DELIMITER = ",|:";
    private static final Pattern CUSTOM_DELEMITER_PATTERN = Pattern.compile("//(.)\\\\n(.*)");
    private static final int CUSTOM_DELIMITER_GROUP_INDEX = 1;
    private static final int SPLIT_GROUP_INDEX = 2;

    public int[] separate(String value) {
        return mapToInt(splitWithDelimiter(value));
    }

    private String[] splitWithDelimiter(String value) {
        Matcher matcher = CUSTOM_DELEMITER_PATTERN.matcher(value);
        if (matcher.find()) {
            String customDelimiter = matcher.group(CUSTOM_DELIMITER_GROUP_INDEX);
            return matcher.group(SPLIT_GROUP_INDEX).split(customDelimiter);
        }
        return value.split(DELIMITER);
    }

    private int[] mapToInt(String[] values) {
        int[] numbers = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            validateNumberValue(values[i]);
            numbers[i] = Integer.parseInt(values[i]);
            validatePositiveNumber(numbers[i]);
        }
        return numbers;
    }

    private void validateNumberValue(String value) {
        try {
            Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NUMBER_FORMAT_ERROR_MESSAGE);
        }
    }

    private void validatePositiveNumber(int number) {
        if (number < 0) {
            throw new IllegalArgumentException(NOT_POSITIVE_ERROR_MESSAGE);
        }
    }
}
