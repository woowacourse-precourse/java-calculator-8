package calculator.service;

import java.util.Arrays;
import java.util.List;

public class StringService {

    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";
    private static final String DEFAULT_DELIMITER = ",|:";

    public List<Integer> getNumbersFromString(String input) {
        String delimiter = DEFAULT_DELIMITER;

        String customDelimiter = getCustomDelimiter(input);
        if (customDelimiter.length() == 1) {
            delimiter += "|" + customDelimiter;
            input = input.substring(CUSTOM_DELIMITER_PREFIX.length() + CUSTOM_DELIMITER_SUFFIX.length() + 1);
        }

        try {
            List<Integer> nums = Arrays
                    .stream(input.split(delimiter))
                    .map(Integer::parseInt)
                    .toList();

            if (nums.stream().anyMatch(num -> num <= 0)) throw new IllegalArgumentException();
            return nums;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

    private String getCustomDelimiter(String input) {
        int prefixIndex = input.indexOf(CUSTOM_DELIMITER_PREFIX);
        int suffixIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        if (prefixIndex == -1 && suffixIndex == -1) return "";
        else if (prefixIndex == -1 || suffixIndex == -1) throw new IllegalArgumentException();

        String customDelimiter = input.substring(prefixIndex + CUSTOM_DELIMITER_PREFIX.length(), suffixIndex);
        if (customDelimiter.length() > 1) throw new IllegalArgumentException();
        return customDelimiter;
    }
}
