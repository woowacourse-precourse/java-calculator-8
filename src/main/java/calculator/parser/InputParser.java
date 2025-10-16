package calculator.parser;

import static calculator.validator.DelimiterValidator.MAX_DELIMITER_LENGTH;

import calculator.domain.Delimiter;
import calculator.validator.NumberValidator;
import java.util.List;

public final class InputParser {

    private InputParser() {}

    public static List<Integer> parse(String input) {
        String delimiter = extractDelimiter(input);
        String numbersInput = extractNumbersInput(delimiter, input);

        List<Integer> numbers = NumberParser.parse(numbersInput, delimiter);
        NumberValidator.validatePositive(numbers);

        return numbers;
    }

    private static String extractDelimiter(String input) {
        String delimiter = Delimiter.DEFAULT;

        String customDelimiter = DelimiterParser.parse(input);
        if (customDelimiter.length() == MAX_DELIMITER_LENGTH) {
            delimiter += "|" + customDelimiter;
        }

        return delimiter;
    }

    private static String extractNumbersInput(String delimiter, String input) {
        if (delimiter.length() > Delimiter.DEFAULT.length()) {
            int prefixLength = Delimiter.CUSTOM_PREFIX.length()
                    + MAX_DELIMITER_LENGTH
                    + Delimiter.CUSTOM_SUFFIX.length();
            return input.substring(prefixLength);
        }

        return input;
    }
}
