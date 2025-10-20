package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class StringCalculator {
    private static final String DEFAULT_DELIMITER_REGEX = ",|:";
    private static final Pattern CUSTOM_DELIMITER_PATTERN =
            Pattern.compile("^//(.+)\\\\n(.*)$");

    private StringCalculator() {}

    public static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }

        String numbers = input;
        String delimiterRegex = DEFAULT_DELIMITER_REGEX;
        return 0;
    }

}
