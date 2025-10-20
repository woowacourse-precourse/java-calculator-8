package calculator.domain;

import java.util.regex.Pattern;

public final class Delimiters {
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_PREFIX = "//";
    private static final String CUSTOM_SUFFIX = "\n";
    
    private final String regex;
    
    private Delimiters(String regex) {
        this.regex = regex;
    }
    
    public static Delimiters from(String input) {
        if (hasCustomDelimiter(input)) {
            return new Delimiters(extractCustomDelimiter(input));
        }
        return new Delimiters(DEFAULT_DELIMITER);
    }
    
    private static boolean hasCustomDelimiter(String input) {
        return input != null && input.startsWith(CUSTOM_PREFIX) && input.contains(CUSTOM_SUFFIX);
    }
    
    private static String extractCustomDelimiter(String input) {
        int start = CUSTOM_PREFIX.length();
        int end = input.indexOf(CUSTOM_SUFFIX);
        String delimiter = input.substring(start, end);
        return Pattern.quote(delimiter);
    }
    
    public String stripHeader(String input) {
        if (hasCustomDelimiter(input)) {
            int headerEnd = input.indexOf(CUSTOM_SUFFIX) + CUSTOM_SUFFIX.length();
            return input.substring(headerEnd);
        }
        return input;
    }
    
    public String regex() {
        return regex;
    }
}
