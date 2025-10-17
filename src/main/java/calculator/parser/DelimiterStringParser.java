package calculator.parser;

import static calculator.constants.ExceptionMessage.CUSTOM_DELIMITER_CANNOT_BE_NUMBER;

import calculator.domain.NumberValue;
import calculator.domain.NumberValues;
import java.util.Arrays;
import java.util.List;

public class DelimiterStringParser implements Parser {
    private static final String CHECK_CUSTOM_DELIMITER_REGEX = "^//.\\\\n.*";
    private static final String DELIMITER_REGEX_PREFIX = "[,|:|";
    private static final String DELIMITER_REGEX_SUFFIX = "]";
    private static final Integer CUSTOM_DELIMITER_INDEX = 2;
    private static final Integer CUSTOM_DELIMITER_END_INDEX = 5;

    public NumberValues parse(String input) {
        input = input.trim();
        String DELIMITER_REGEX = DELIMITER_REGEX_PREFIX + DELIMITER_REGEX_SUFFIX;

        if (checkIsCustomDelimiter(input)) {
            char customDelimiter = input.charAt(CUSTOM_DELIMITER_INDEX);

            validateIsNotNumber(customDelimiter);

            input = input.substring(CUSTOM_DELIMITER_END_INDEX);
            DELIMITER_REGEX = combineCustomRegex(customDelimiter);
        }

        String[] tokens = input.split(DELIMITER_REGEX);
        List<NumberValue> numberValues = Arrays.stream(tokens).map(NumberValue::new).toList();
        return new NumberValues(numberValues);
    }

    private boolean checkIsCustomDelimiter(String input) {
        return input.matches(CHECK_CUSTOM_DELIMITER_REGEX);
    }

    private void validateIsNotNumber(char customDelimiter) {
        if (Character.isDigit(customDelimiter)) {
            throw new IllegalArgumentException(CUSTOM_DELIMITER_CANNOT_BE_NUMBER.getMessage());
        }
    }

    private String combineCustomRegex(char customDelimiter) {
        return DELIMITER_REGEX_PREFIX + customDelimiter + DELIMITER_REGEX_SUFFIX;
    }
}
