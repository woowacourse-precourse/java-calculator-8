package calculator.util;

import calculator.domain.CustomDelimiter;
import calculator.domain.DefaultDelimiter;
import calculator.domain.Delimiter;
import calculator.domain.Numbers;
import calculator.exception.ErrorCode;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterNumbersParser {

    private static final String CUSTOM_DELIMITER = "customDelimiter";
    private static final String NUMBERS = "numbers";
    private static final String CUSTOM_DELIMITER_REGEX = "//(?<%s>\\D+)\\\\n(?<%s>(\\d+\\D+)*\\d+)"
            .formatted(CUSTOM_DELIMITER, NUMBERS);

    public static Delimiter parseDelimiter(String input) {
        Pattern pattern = Pattern.compile(CUSTOM_DELIMITER_REGEX);
        Matcher matcher = pattern.matcher(input);
        if (matcher.matches()) {
            return new CustomDelimiter(matcher.group(CUSTOM_DELIMITER));
        }
        return new DefaultDelimiter();
    }

    public static Numbers parseNumbers(String input, Delimiter delimiter) {
        Pattern pattern = Pattern.compile(CUSTOM_DELIMITER_REGEX);
        Matcher matcher = pattern.matcher(input);
        String numbersGroup = input;
        if (matcher.matches()) {
            numbersGroup = matcher.group(NUMBERS);
        }
        List<Integer> numbers = splitNumbersWithDelimiter(numbersGroup, delimiter);
        return new Numbers(numbers);
    }

    private static List<Integer> splitNumbersWithDelimiter(String number, Delimiter delimiter) {
        String[] numbers = number.split(delimiter.getDelimiter());
        try {
            return Arrays.stream(numbers)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorCode.INVALID_INPUT.getMessage());
        }
    }
}
