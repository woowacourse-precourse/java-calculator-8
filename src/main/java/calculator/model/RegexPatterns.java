package calculator.model;

import java.util.regex.Pattern;

public final class RegexPatterns {

    public static final String DEFAULT_DELIMITERS = ",:";
    public static final Pattern CUSTOM_PATTERN = Pattern.compile("//(.)\\\\n(.*)");
    public static final Pattern NEGATIVE_NUMBER_PATTERN = Pattern.compile("-\\d+");
}
