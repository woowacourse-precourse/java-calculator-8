package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterParser {
    private static final String DEFAULT_DELIMITERS = ",:";
    private static final String CUSTOM_DELIMITER_PATTERN = "//(.+)\n(.*)";
    private static final Pattern CUSTOM_PATTERN = Pattern.compile(CUSTOM_DELIMITER_PATTERN);
    
    public String[] parse(String input) {
        // Handling empty strings
        if (input == null || input.isEmpty()) {
            return new String[]{"0"};
        }
        
        String normalizedInput = normalizeInput(input);
        
        if (hasCustomDelimiter(normalizedInput)) {
            return parseWithCustomDelimiter(normalizedInput);
        }
        
        return parseWithDefaultDelimiters(normalizedInput);
    }
    
    private String normalizeInput(String input) {
        if (input == null) {
            return input;
        }
        return input.replace("\\n", "\n");
    }
    
    private boolean hasCustomDelimiter(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        return CUSTOM_PATTERN.matcher(input).matches();
    }
    
    private String[] parseWithCustomDelimiter(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력값이 null입니다.");
        }
        
        Matcher matcher = CUSTOM_PATTERN.matcher(input);
        matcher.matches();

        String customDelimiter = matcher.group(1);
        String numbers = matcher.group(2);
        
        if (customDelimiter.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 한 글자만 허용됩니다: " + customDelimiter);
        }
        
        if (numbers.isEmpty()) {
            return new String[]{"0"};
        }
            
        // Mixed use of custom and default delimiters is possible
        String delimiterPattern = "[" + Pattern.quote(customDelimiter) + DEFAULT_DELIMITERS + "]";
        String[] result = numbers.split(delimiterPattern);
        
        if (result.length == 0) {
            return new String[]{"0"};
        }
        
        return result;
    }
    
    private String[] parseWithDefaultDelimiters(String input) {
        return input.split("[" + DEFAULT_DELIMITERS + "]");
    }
}