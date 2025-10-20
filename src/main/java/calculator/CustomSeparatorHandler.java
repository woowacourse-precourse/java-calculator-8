package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CustomSeparatorHandler {
    public static final String CUSTOM_SEPARATOR_PATTERN = "^//(.+?)\\\\n";

    public static boolean hasCustomSeparator(String input) {
        Pattern pattern  = Pattern.compile(CUSTOM_SEPARATOR_PATTERN);
        return pattern.matcher(input).find();
    }

    public static String getCustomSeparator(String input) {
        Pattern pattern  = Pattern.compile(CUSTOM_SEPARATOR_PATTERN);
        Matcher matcher = pattern.matcher(input);

        if(!matcher.find()) {
            throw new IllegalArgumentException("커스텀 구분자가 존재하지 않습니다");
        }

        String customSeparator = matcher.group(1);

        validateCustomSeparator(customSeparator);

        return customSeparator;
    }

    private static void validateCustomSeparator(String customSeparator) {
        if (customSeparator.length() > 1)
            throw new IllegalArgumentException("커스텀 구분자는 하나의 문자여야 합니다.");

        if (customSeparator.equals("-"))
            throw new IllegalArgumentException("-는 커스텀 구분자가 될 수 없습니다");
    }

    public static String removeCustomSeparatorPattern(String input, String customSeparator) {
        return input.replaceFirst(CUSTOM_SEPARATOR_PATTERN, "");
    }
}
