package calculator;

import java.util.regex.Pattern;

public class StringCalculator {
    private static final Pattern CUSTOM = Pattern.compile("^//(.)\\n(.*)$");
    private static final String sep = "[,:]";

    public static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }
        return 0;
    }

}