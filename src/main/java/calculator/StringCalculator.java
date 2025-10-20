package calculator;

import java.util.regex.Pattern;
public class StringCalculator {
    private static final String DEFAULT_DELIMS = ",|:";

    public static int add(String input) {
        if(input.isBlank()) {
            return 0;
        }

        String numbers = input;
        String delimiters = DEFAULT_DELIMS;

        // set custom delimiter
        if(numbers.startsWith("//")) {

        }
    }
}
