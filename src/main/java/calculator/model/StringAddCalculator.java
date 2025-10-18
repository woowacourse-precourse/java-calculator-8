package calculator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import static calculator.constants.Delimiter.*;

public class StringAddCalculator {

    public int calculate(String inputString) {
        InputValidator.validate(inputString);

        List<Integer> numbers = splitNumbers(inputString);

        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    private List<Integer> splitNumbers(String inputString) {
        List<Integer> numbers = new ArrayList<>();

        String[] tokens;

        if (inputString.startsWith(CUSTOM_SEPARATOR_PREFIX)) {
            int suffixIndex = inputString.indexOf(CUSTOM_SEPARATOR_SUFFIX);
            boolean escapedNewline = false;
            if (suffixIndex == -1) {
                suffixIndex = inputString.indexOf("\\n");
                if (suffixIndex != -1) escapedNewline = true;
            }

            int suffixLen = escapedNewline ? 2 : CUSTOM_SEPARATOR_SUFFIX.length();
            String customDelimiter = inputString.substring(
                    CUSTOM_SEPARATOR_PREFIX.length(),
                    suffixIndex
            );
            String numbersPart = inputString.substring(suffixIndex + suffixLen);

            String quote = Pattern.quote(customDelimiter);
            tokens = numbersPart.split(quote);
        } else {
            tokens = inputString.split(DEFAULT_DELIMITER);
        }

        for (String token : tokens) {
            numbers.add(Integer.parseInt(token));
        }

        return numbers;
    }
}
