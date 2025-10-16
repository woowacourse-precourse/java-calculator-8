package calculator.service;

import static calculator.validator.CustomDelimiterValidator.MAX_DELIMITER_LENGTH;

import calculator.domain.Delimiter;
import calculator.parser.DelimiterParser;
import java.util.Arrays;
import java.util.List;

public class StringService {

    public List<Integer> getNumbersFromString(String input) {
        String delimiter = Delimiter.DEFAULT;

        String customDelimiter = DelimiterParser.parse(input);
        if (customDelimiter.length() == MAX_DELIMITER_LENGTH) {
            delimiter += "|" + customDelimiter;
            input = input.substring(
                    Delimiter.CUSTOM_PREFIX.length() + Delimiter.CUSTOM_SUFFIX.length() + MAX_DELIMITER_LENGTH);
        }

        try {
            List<Integer> nums = Arrays
                    .stream(input.split(delimiter))
                    .map(Integer::parseInt)
                    .toList();

            if (nums.stream().anyMatch(num -> num <= 0)) {
                throw new IllegalArgumentException();
            }
            return nums;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }
}
