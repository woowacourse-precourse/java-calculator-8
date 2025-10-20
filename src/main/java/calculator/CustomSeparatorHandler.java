package calculator;

import java.util.regex.Pattern;

public class CustomSeparatorHandler {
    public static final String CUSTOM_SEPARATOR_PATTERN = "^//(.+?)\\\\n";

    public static boolean hasCustomSeparator(String input) {
        Pattern pattern  = Pattern.compile(CUSTOM_SEPARATOR_PATTERN);
        return pattern.matcher(input).find();
    }
}
