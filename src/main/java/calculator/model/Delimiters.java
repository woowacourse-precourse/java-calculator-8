package calculator.model;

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
            validateCustomDelimiterFormat(input);
            String customDelimiter = extractCustomDelimiter(input);
            String combinedRegex = "[" + customDelimiter.replaceAll("\\[|\\]", "") + 
                    ",:]";
            return new Delimiters(combinedRegex);
        }
        return new Delimiters(DEFAULT_DELIMITER);
    }
    
    private static boolean hasCustomDelimiter(String input) {
        return input != null && input.startsWith(CUSTOM_PREFIX) && 
                (input.contains(CUSTOM_SUFFIX) || input.contains("\r"));
    }
    
    private static void validateCustomDelimiterFormat(String input) {
        if (!input.startsWith(CUSTOM_PREFIX)) {
            throw new IllegalArgumentException("커스텀 구분자 형식 오류");
        }
        
        if (input.contains("\r")) {
            throw new IllegalArgumentException("커스텀 구분자 형식 오류");
        }
        
        int newlineIndex = input.indexOf(CUSTOM_SUFFIX);
        if (newlineIndex == -1 || newlineIndex == CUSTOM_PREFIX.length()) {
            throw new IllegalArgumentException("커스텀 구분자 형식 오류");
        }
        
        String delimiter = input.substring(CUSTOM_PREFIX.length(), newlineIndex);
        if (delimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자 형식 오류");
        }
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
