package calculator.parser;

import calculator.validator.NumberValidator;
import java.util.Arrays;
import java.util.List;

public final class NumberParser {

    private NumberParser() {}

    public static List<Integer> parse(String input, String delimiter) {
        String[] tokens = input.split(delimiter);

        NumberValidator.validateNumericFormats(tokens);

        return Arrays.stream(tokens)
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }
}
